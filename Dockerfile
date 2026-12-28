# Stages: poms (the POMs alone, for the cache of the libraries), builder (the application, installed into the local Maven
# repository), plugins-build and plugins (all
# plugins and the extensions of the submodule marginalia/commons-extensions, built against the builder's application: marginalia/plugins/docker-compose.yml builds the target plugins)
# and runtime (the image, the default target, so it must stay the last stage). The application image and the plugin
# image share the builder stage, so a server that builds both (rebuild.sh) compiles the application once: the second
# build finds it in Docker's build cache.

# Only the POMs of the whole tree (the platform, the application, the libraries, the plugins, the extensions of the
# submodule), in their folders: the builder downloads the libraries of all of them before it copies any source, so that layer is
# rebuilt only when a POM changes. A COPY can't keep the folders of a wildcard without BuildKit, hence a stage of its own; its
# result is the same files as long as the POMs are the same, so the COPY --from below stays cached.
FROM alpine:3 AS poms

COPY pom.xml /build/pom.xml
COPY marginalia /build/marginalia
RUN find /build/marginalia -type f ! -name pom.xml -delete \
    && find /build/marginalia -depth -type d -empty -delete

FROM maven:3.10.2-eclipse-temurin-27 AS builder

# libatomic: the Node.js that Vaadin downloads for the frontend build needs it (from Node 26 on), the Maven image has none
RUN apt-get update && apt-get install -y --no-install-recommends libatomic1 && rm -rf /var/lib/apt/lists/*

WORKDIR /build/marginalia

# Cache dependencies: everything the reactor of the root POM needs (the libraries and the Maven plugins of the platform, the
# application, the libraries of marginalia/libs, the plugins and the extensions), its own modules left out. What go-offline can't
# see (what a Maven plugin loads while it runs, Node.js and the npm packages of the frontend) is downloaded by the builds below.
# marginalia/platform is the git submodule llm-vaadin-commons: an empty folder means it was not checked out
COPY --from=poms /build /build
RUN mvn dependency:go-offline -B -f /build/pom.xml

# Copy source code and build the platform (with its protocol), then the application
COPY marginalia/platform/protocol/src ./platform/protocol/src
COPY marginalia/platform/src ./platform/src
COPY marginalia/src ./src
# the user manual (Markdown) is packed into the WAR for the in-app help, see <resources> in marginalia/pom.xml
COPY manual/user /build/manual/user
# and its translations (translations/<language>/user), read by the help in the language of the user
COPY translations /build/translations
COPY .git /build/.git
# One reactor build of the platform (with its protocol and the parent POM) and the application. install, not just package: the
# platform JAR, the classes JAR and the parent POM go into the local Maven repository, where the plugins find them
# (plugins-build starts from this stage). Then everything the later stages don't need is deleted in the same step, so it never
# gets into the layer: the frontend tooling (node_modules, Node.js in ~/.vaadin, the npm cache), target/ except the WAR, and
# the WAR's copy in the local repository.
RUN mvn clean install -DskipTests -B -f /build/pom.xml -pl marginalia -am \
    && rm -rf node_modules "$HOME/.vaadin" "$HOME/.npm" "$HOME/.cache" platform/target platform/protocol/target \
    && find target -mindepth 1 -maxdepth 1 ! -name '*.war' -exec rm -rf {} + \
    && find "$HOME/.m2/repository/io/github/enerccio/marginalia" -name '*.war' -delete

# The libraries the plugins share (marginalia/libs), every plugin and the extensions of the submodule
# marginalia/commons-extensions, built against what the builder installed. Not needed by the runtime image: BuildKit skips this
# stage there, the classic builder builds it too (cached after a plugin build).
FROM builder AS plugins-build

# One build of the root reactor, in one Maven (a run per plugin, each starting Maven and reading the repository again, took
# three times as long). The platform and the application are left out: their JARs are the ones the builder installed. The tests
# are not compiled (nothing uses a test JAR of these). Not in parallel: it saves no time (the plugins weave with AspectJ, which
# uses much memory) and a thread per CPU ran out of heap. The JARs of the libraries are not copied out, the plugins embed them.
COPY marginalia/libs ./libs
COPY marginalia/plugins ./plugins
COPY marginalia/commons-extensions ./commons-extensions
RUN mvn package -Dmaven.test.skip=true -B -f /build/pom.xml \
        -pl '!marginalia/platform/protocol,!marginalia/platform,!marginalia' \
    && mkdir /jars \
    && cp plugins/*/target/*.jar commons-extensions/*/target/*.jar /jars/

# The plugin JARs; the command copies them into the mounted folder /output, replacing the ones from an earlier build
# (a bind mount exists only when a container runs, so they can't be copied out during the build)
FROM alpine:3 AS plugins

COPY --from=plugins-build /jars /jars

CMD ["sh", "-c", "mkdir -p /output && rm -f /output/*.jar && cp /jars/*.jar /output/ && ls -l /output"]

FROM jetty:12-jdk25-eclipse-temurin AS runtime

# first, before anything that changes with the source (the WAR): this layer stays cached over normal deploys
USER root
# ffmpeg is optional: the Audiobook plugin offers the m4b export, the wav storage and the variations of voices for unnamed speakers (its rubberband
# filter) only when it finds the program. Build without it (about 200 MB
# smaller) with --build-arg WITH_FFMPEG=false
ARG WITH_FFMPEG=true
RUN if [ "$WITH_FFMPEG" = "true" ]; then \
        apt-get update && apt-get install -y --no-install-recommends ffmpeg && rm -rf /var/lib/apt/lists/*; \
    fi

USER jetty
WORKDIR $JETTY_BASE

RUN java -jar "$JETTY_HOME/start.jar" --create-startd \
    --add-modules=server,http,ee11-deploy,ee11-websocket-jakarta,ee11-webapp,ee11-jsp

COPY --from=builder /build/marginalia/target/*.war $JETTY_BASE/webapps/ROOT.war

# session cookie of its own: cookies are per host, not per port, so the plain JSESSIONID of another Java web application
# on the same host (another one on the platform, a second Marginalia) would replace this one's on every visit.
# Override it in docker-compose.yml (MARGINALIA_SESSION_COOKIE) to run two of these images on one host
ENV MARGINALIA_SESSION_COOKIE=JSESSIONID_MARGINALIA

USER root
RUN mkdir -p /var/marginalia/.marginalia && chown -R jetty:jetty /var/marginalia
# no COPY --chmod: it needs BuildKit, which the classic builder of older docker/docker-compose v1 lacks
COPY docker-entrypoint.sh /usr/local/bin/marginalia-entrypoint.sh
RUN chmod 755 /usr/local/bin/marginalia-entrypoint.sh

# starts as root to fix the owner of the data folder (a bind mount created by Docker is owned by root), then runs
# Jetty as jetty, see docker-entrypoint.sh
EXPOSE 8080

# healthy when /health answers 200 (the application is up and the database answers); the image has no curl, so bash opens
# the socket. Vaadin takes a while to start, hence the long start period
HEALTHCHECK --interval=30s --timeout=5s --start-period=120s --retries=3 \
    CMD bash -c 'exec 3<>/dev/tcp/127.0.0.1/8080 && printf "GET /health HTTP/1.0\r\nHost: localhost\r\n\r\n" >&3 && head -n1 <&3 | grep -q "HTTP/1\.. 200"' || exit 1

ENTRYPOINT ["/usr/local/bin/marginalia-entrypoint.sh"]
CMD ["java", "-jar", "/usr/local/jetty/start.jar"]