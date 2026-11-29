package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.llm.commons.domain.service.impl.ExtensionLogger;
import com.github.enerccio.llm.commons.domain.service.impl.ExtensionServiceImpl;
import com.github.enerccio.llm.commons.domain.service.impl.NotificationServiceImpl;
import com.github.enerccio.llm.commons.domain.service.impl.OsgiServiceImpl;
import com.github.enerccio.llm.commons.domain.service.impl.ToolServiceImpl;

import com.github.enerccio.llm.commons.Configuration;
import com.github.enerccio.llm.commons.domain.security.AdminGuard;
import com.github.enerccio.llm.commons.domain.service.ExtensionVerificationException;
import com.github.enerccio.marginalia.domain.service.IPCService;
import com.github.enerccio.llm.commons.domain.service.OsgiService;
import com.github.enerccio.llm.commons.domain.service.OsgiService.ExtensionReport;
import com.github.enerccio.marginalia.extensions.InheritedSettingRegistry;
import com.github.enerccio.llm.commons.extensions.ApplicationExtension;
import com.github.enerccio.marginalia.instruct.fixture.verify.VerifyFixtures;
import com.github.enerccio.llm.commons.loc.Language;
import com.github.enerccio.llm.commons.loc.LocalizationBundleEN;
import com.github.enerccio.llm.commons.loc.LocalizationImpl;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.test.ExpectedLog;
import com.github.enerccio.marginalia.ui.menu.StoryMenuRegistry;
import com.vaadin.flow.component.html.Div;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.osgi.framework.Bundle;
import org.osgi.framework.ServiceReference;
import org.osgi.framework.launch.Framework;
import org.springframework.test.util.ReflectionTestUtils;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.jar.Attributes;
import java.util.jar.JarOutputStream;
import java.util.jar.Manifest;
import java.util.zip.ZipEntry;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Loading, replacing and unloading extensions on a real OSGi framework, with test bundles built on the fly (see
 * {@link TestExtensionActivator}).
 */
class OsgiServiceImplTest {

    @TempDir
    File home;

    private File extensions;
    private IPCService ipc;
    private OsgiServiceImpl service;
    private LocalizationImpl localization;
    private ExpectedLog log;
    private long applicationTimestamp;

    @BeforeEach
    void setUp() throws Exception {
        TestExtensionActivator.LOADED.clear();
        TestExtensionActivator.UNLOADED.clear();

        Configuration configuration = new Configuration();
        configuration.setFolder(home);
        configuration.afterPropertiesSet();

        applicationTimestamp = 0;
        service = new OsgiServiceImpl() {
            @Override
            protected long applicationTimestamp() {
                return applicationTimestamp;
            }
        };
        ReflectionTestUtils.setField(service, "configuration", configuration);
        ReflectionTestUtils.setField(service, "extensionService", new ExtensionServiceImpl());
        ipc = new IPCServiceImpl();
        ReflectionTestUtils.setField(service, "registrations", List.of(ipc, new ToolServiceImpl(), new StoryMenuRegistry(),
                new InheritedSettingRegistry(), new NotificationServiceImpl()));
        localization = new LocalizationImpl();
        localization.setBundles(List.of(new LocalizationBundleEN()));
        ReflectionTestUtils.setField(service, "localization", localization);
        // the administrator check is covered with the Spring context, here the current user is not available
        ReflectionTestUtils.setField(service, "adminGuard", new AdminGuard() {
            @Override
            public void requireAdmin() {
            }
        });
        service.afterPropertiesSet();
        extensions = new File(service.getExtensionsPath());
        log = ExpectedLog.capture(OsgiServiceImpl.class);
    }

    @AfterEach
    void tearDown() {
        service.destroy();
        log.close();
    }

    private static byte[] bundle(String symbolicName, String version, String... headers) throws IOException {
        return bundleWith(symbolicName, version, List.of(), headers);
    }

    /**
     * A bundle with a decorator registration for a class that doesn't exist: it fails the verification.
     */
    private static byte[] invalidBundle(String symbolicName, String version) throws IOException {
        return bundleWith(symbolicName, version, List.of("VerifyFixtures$BrokenTargets.class"));
    }

    private static byte[] bundleWith(String symbolicName, String version, List<String> classes, String... headers) throws IOException {
        Manifest manifest = new Manifest();
        Attributes attributes = manifest.getMainAttributes();
        attributes.put(Attributes.Name.MANIFEST_VERSION, "1.0");
        attributes.putValue("Bundle-ManifestVersion", "2");
        attributes.putValue("Bundle-SymbolicName", symbolicName);
        attributes.putValue("Bundle-Version", version);
        attributes.putValue("Bundle-Activator", TestExtensionActivator.class.getName());
        for (String header : headers) {
            // "Name=value" or only the name, then the value is "true"
            int equals = header.indexOf('=');
            attributes.putValue(equals < 0 ? header : header.substring(0, equals), equals < 0 ? "true" : header.substring(equals + 1));
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try (JarOutputStream jar = new JarOutputStream(out, manifest)) {
            // the manifest is all a test bundle needs, classes are only read by the verification
            for (String name : classes) {
                String path = VerifyFixtures.class.getPackageName().replace('.', '/') + "/" + name;
                jar.putNextEntry(new ZipEntry(path));
                try (var in = VerifyFixtures.class.getClassLoader().getResourceAsStream(path)) {
                    jar.write(in.readAllBytes());
                }
                jar.closeEntry();
            }
        }
        return out.toByteArray();
    }

    private void writeJar(String name, byte[] data) throws IOException {
        Files.write(new File(extensions, name).toPath(), data);
    }

    private List<String> jarNames() {
        String[] names = extensions.list((dir, name) -> name.endsWith(".jar"));
        Arrays.sort(names);
        return Arrays.asList(names);
    }

    /**
     * Verification reports next to the JARs.
     */
    private List<String> reportNames() {
        String[] names = extensions.list((dir, name) -> name.endsWith(".valid") || name.endsWith(".invalid"));
        Arrays.sort(names);
        return Arrays.asList(names);
    }

    private Bundle bundleNamed(String symbolicName) {
        return service.getBundles().stream().filter(b -> symbolicName.equals(b.getSymbolicName())).findFirst().orElseThrow();
    }

    private ApplicationExtension extensionOf(Bundle bundle) throws Exception {
        ServiceReference<?> reference = service.getServices(bundle, ApplicationExtension.class).getFirst();
        return (ApplicationExtension) service.getContext().getService(reference);
    }

    @Test
    void installAndUninstallNeedAnAdministrator() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        service.start();
        Bundle installed = bundleNamed("test.a");
        ReflectionTestUtils.setField(service, "adminGuard", new AdminGuard() {
            @Override
            public void requireAdmin() {
                throw new SecurityException("denied");
            }
        });

        assertThatThrownBy(() -> service.installPackage("b.jar", bundle("test.b", "1.0.0"))).isInstanceOf(SecurityException.class);
        assertThatThrownBy(() -> service.uninstallPackage(installed)).isInstanceOf(SecurityException.class);

        assertThat(jarNames()).containsExactly("a.jar");
        assertThat(installed.getState()).isEqualTo(Bundle.ACTIVE);
    }

    @Test
    void brokenJarsDontStopOtherExtensionsFromLoading() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        writeJar("a-copy.jar", bundle("test.a", "1.0.0"));
        writeJar("b.jar", "not a jar".getBytes(StandardCharsets.UTF_8));
        writeJar("c.jar", bundle("test.c", "1.0.0", "X-Test-Fail-Start"));
        writeJar("d.jar", bundle("test.d", "1.0.0", "X-Test-Fail-Load"));
        writeJar("e.jar", bundle("test.e", "1.0.0"));

        service.start();

        assertThat(TestExtensionActivator.LOADED).containsEntry("test.a:1.0.0", 1).containsEntry("test.e:1.0.0", 1);
        assertThat(bundleNamed("test.a").getState()).isEqualTo(Bundle.ACTIVE);
        assertThat(bundleNamed("test.e").getState()).isEqualTo(Bundle.ACTIVE);
        // bundles that failed are listed, not active
        assertThat(bundleNamed("test.c").getState()).isNotEqualTo(Bundle.ACTIVE);
        assertThat(bundleNamed("test.d").getState()).isNotEqualTo(Bundle.ACTIVE);
        // a failed load is undone
        assertThat(TestExtensionActivator.UNLOADED).containsEntry("test.d:1.0.0", 1);
        assertThat(log.errors()).anyMatch(m -> m.contains("b.jar")).anyMatch(m -> m.contains("a-copy.jar") || m.contains("a.jar"))
                .anyMatch(m -> m.contains("test.c")).anyMatch(m -> m.contains("test.d"));
    }

    @Test
    void extensionBuiltForAnotherVersionFailsAloneAndIsMarkedInvalid() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        writeJar("l.jar", bundle("test.l", "1.0.0", "X-Test-Link-Error-Load"));
        writeJar("z.jar", bundle("test.z", "1.0.0", "X-Test-Link-Error-Language"));

        service.start();

        assertThat(bundleNamed("test.a").getState()).isEqualTo(Bundle.ACTIVE);
        for (String name : List.of("test.l", "test.z")) {
            Bundle failed = bundleNamed(name);
            assertThat(failed.getState()).isNotEqualTo(Bundle.ACTIVE);
            assertThat(TestExtensionActivator.UNLOADED).containsEntry(name + ":1.0.0", 1);
            assertThat(service.getVerificationReport(failed).valid()).isFalse();
            assertThat(service.getVerificationReport(failed).text()).contains("another version of the application");
        }
        assertThat(service.getVerificationReport(bundleNamed("test.z")).text()).contains("NoSuchFieldError", "LABEL_GONE");
        assertThat(service.getInvalidExtensions()).extracting(Bundle::getSymbolicName).containsExactlyInAnyOrder("test.l", "test.z");
        assertThat(log.errors()).anyMatch(m -> m.contains("l.jar")).anyMatch(m -> m.contains("z.jar"));

        // the next start keeps them stopped by the report, without loading them again
        service.restart();
        assertThat(TestExtensionActivator.LOADED).containsEntry("test.l:1.0.0", 1).containsEntry("test.z:1.0.0", 1);
        assertThat(bundleNamed("test.a").getState()).isEqualTo(Bundle.ACTIVE);
    }

    @Test
    void uploadBuiltForAnotherVersionIsRejectedAndKeepsTheInstalledVersion() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        service.start();

        assertThatThrownBy(() -> service.installPackage("a.jar", bundle("test.a", "2.0.0", "X-Test-Link-Error-Load")))
                .isInstanceOf(ExtensionVerificationException.class)
                .hasMessageContaining("NoSuchMethodError");

        Bundle restored = bundleNamed("test.a");
        assertThat(restored.getVersion().toString()).isEqualTo("1.0.0");
        assertThat(restored.getState()).isEqualTo(Bundle.ACTIVE);
    }

    @Test
    void onlyTheNewestVersionOfAnExtensionIsLoadedAtStart() throws Exception {
        writeJar("a-1.0.0.jar", bundle("test.a", "1.0.0"));
        writeJar("a-1.0.10.jar", bundle("test.a", "1.0.10"));
        writeJar("a-1.0.2.jar", bundle("test.a", "1.0.2"));
        writeJar("b-1.0.0.jar", bundle("test.b", "1.0.0"));

        service.start();

        assertThat(service.getBundles()).extracting(b -> b.getSymbolicName() + ":" + b.getVersion())
                .containsExactlyInAnyOrder("test.a:1.0.10", "test.b:1.0.0");
        assertThat(TestExtensionActivator.LOADED).containsOnlyKeys("test.a:1.0.10", "test.b:1.0.0");
        assertThat(log.warnings()).anyMatch(m -> m.contains("a-1.0.0.jar")).anyMatch(m -> m.contains("a-1.0.2.jar"));
        // the skipped versions are kept, out of the way
        assertThat(jarNames()).containsExactlyInAnyOrder("a-1.0.10.jar", "b-1.0.0.jar");
        assertThat(new File(extensions, "old-versions").list()).containsExactlyInAnyOrder("a-1.0.0.jar", "a-1.0.2.jar");
    }

    @Test
    void extensionLanguageIsAvailableWhileItIsLoaded() throws Exception {
        writeJar("lang.jar", bundle("test.lang", "1.0.0", "X-Test-Language=cs"));
        writeJar("other.jar", bundle("test.other", "1.0.0"));
        service.start();
        Language cs = Language.of("cs");
        assertThat(localization.getAvailableLanguages()).containsExactlyInAnyOrder(Language.EN, cs);
        assertThat(localization.getDisplayName(cs)).isEqualTo("Test cs");
        assertThat(localization.getValue(cs, M_L.LABEL_ADD_BOOK)).isEqualTo("add book in cs");

        service.uninstallPackage(bundleNamed("test.lang"));

        assertThat(localization.getAvailableLanguages()).containsExactly(Language.EN);
        assertThat(localization.getValue(cs, M_L.LABEL_ADD_BOOK)).isNotEqualTo("add book in cs");
    }

    @Test
    void extensionCantReplaceALanguage() throws Exception {
        service.start();

        // English belongs to the application
        Bundle en = service.installPackage("en.jar", bundle("test.en", "1.0.0", "X-Test-Language=en"));

        assertThat(en.getState()).isEqualTo(Bundle.ACTIVE);
        assertThat(localization.getAvailableLanguages()).containsExactly(Language.EN);
        assertThat(localization.getDisplayName(Language.EN)).isEqualTo("English");
        assertThat(log.errors()).anyMatch(m -> m.contains("already has"));

        // unloading the extension doesn't take the application's English away
        service.uninstallPackage(en);
        assertThat(localization.getAvailableLanguages()).containsExactly(Language.EN);
    }

    @Test
    void failedExtensionCanBeUnloaded() throws Exception {
        writeJar("c.jar", bundle("test.c", "1.0.0", "X-Test-Fail-Start"));
        service.start();

        service.uninstallPackage(bundleNamed("test.c"));

        assertThat(service.getBundles()).isEmpty();
        assertThat(jarNames()).isEmpty();
    }

    @Test
    void uploadOfInstalledBundleReplacesIt() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        service.start();

        // same file name
        Bundle updated = service.installPackage("a.jar", bundle("test.a", "1.0.1"));

        assertThat(updated.getState()).isEqualTo(Bundle.ACTIVE);
        assertThat(service.getBundles()).extracting(b -> b.getVersion().toString()).containsExactly("1.0.1");
        assertThat(TestExtensionActivator.LOADED).containsEntry("test.a:1.0.0", 1).containsEntry("test.a:1.0.1", 1);
        assertThat(TestExtensionActivator.UNLOADED).containsEntry("test.a:1.0.0", 1);

        // different file name, same symbolic name
        service.installPackage("a-2.jar", bundle("test.a", "1.0.2"));

        assertThat(service.getBundles()).extracting(b -> b.getVersion().toString()).containsExactly("1.0.2");
        assertThat(TestExtensionActivator.UNLOADED).containsEntry("test.a:1.0.1", 1);
        assertThat(jarNames()).containsExactly("a-2.jar");
    }

    @Test
    void failedUploadIsDeletedAndKeepsTheInstalledVersion() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        service.start();

        assertThatThrownBy(() -> service.installPackage("a-new.jar", bundle("test.a", "2.0.0", "X-Test-Fail-Load")))
                .hasMessageContaining("failed");

        assertThat(jarNames()).containsExactly("a.jar");
        Bundle restored = bundleNamed("test.a");
        assertThat(restored.getVersion().toString()).isEqualTo("1.0.0");
        assertThat(restored.getState()).isEqualTo(Bundle.ACTIVE);
        assertThat(TestExtensionActivator.LOADED).containsEntry("test.a:1.0.0", 2);
    }

    @Test
    void uploadThatIsNotABundleLeavesNothingBehind() throws Exception {
        service.start();

        assertThatThrownBy(() -> service.installPackage("x.jar", "not a jar".getBytes(StandardCharsets.UTF_8)))
                .isInstanceOf(IOException.class);
        assertThatThrownBy(() -> service.installPackage("y.jar", bundle("", "1.0.0")))
                .hasMessageContaining("Not an OSGi bundle");

        assertThat(jarNames()).isEmpty();
        assertThat(service.getBundles()).isEmpty();
    }

    @Test
    void uploadedFileNameIsSanitized() throws Exception {
        assertThat(OsgiServiceImpl.sanitizeJarName("../../evil name.jar")).isEqualTo("evil_name.jar");
        assertThat(OsgiServiceImpl.sanitizeJarName("..\\x.jar")).isEqualTo("x.jar");
        assertThat(OsgiServiceImpl.sanitizeJarName(".hidden.jar")).isEqualTo("hidden.jar");
        assertThat(OsgiServiceImpl.sanitizeJarName(null)).isEqualTo("extension.jar");

        service.start();
        service.installPackage("../outside.jar", bundle("test.a", "1.0.0"));

        assertThat(jarNames()).containsExactly("outside.jar");
        assertThat(new File(home, "outside.jar")).doesNotExist();
    }

    @Test
    void stopUnloadsExtensionsAndStopsTheFramework() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        service.start();
        Framework framework = (Framework) ReflectionTestUtils.getField(service, "f");

        service.destroy();

        assertThat(TestExtensionActivator.UNLOADED).containsEntry("test.a:1.0.0", 1);
        assertThat(framework.getState()).isNotEqualTo(Bundle.ACTIVE);
        assertThat(service.getBundles()).isEmpty();
    }

    @Test
    void componentCallbacksAreDroppedWithTheExtension() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        service.start();
        Bundle bundle = bundleNamed("test.a");
        ApplicationExtension extension = extensionOf(bundle);
        Map<Object, ?> callbacks = (Map<Object, ?>) ReflectionTestUtils.getField(service, "componentCallbacks");

        service.bindAttachableComponent(new Div(), () -> {
        }, extension);
        assertThat(callbacks).containsKey(extension);

        service.uninstallPackage(bundle);

        assertThat(callbacks).doesNotContainKey(extension);
        assertThatThrownBy(() -> service.bindAttachableComponent(new Div(), () -> {
        }, extension)).isInstanceOf(IllegalStateException.class).hasMessageContaining("not loaded");
    }

    /**
     * Records the events as {@code loaded:symbolicName} / {@code unloaded:symbolicName}.
     */
    private static class RecordingListener implements OsgiService.ExtensionListener {

        final List<String> events = new java.util.concurrent.CopyOnWriteArrayList<>();

        @Override
        public void extensionLoaded(Bundle bundle, ApplicationExtension extension) {
            events.add("loaded:" + bundle.getSymbolicName());
        }

        @Override
        public void extensionUnloaded(Bundle bundle, ApplicationExtension extension) {
            events.add("unloaded:" + bundle.getSymbolicName());
        }
    }

    @Test
    void listenersAreToldAboutLoadedAndUnloadedExtensions() throws Exception {
        RecordingListener listener = new RecordingListener();
        service.addExtensionListener(listener);
        service.addExtensionListener(listener);
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        service.start();

        assertThat(listener.events).containsExactly("loaded:test.a");
        assertThat(service.getLoadedExtensions()).extracting(l -> l.bundle().getSymbolicName()).containsExactly("test.a");

        // replacing: the old one is unloaded, the new one loaded
        service.installPackage("a.jar", bundle("test.a", "1.0.1"));
        assertThat(listener.events).containsExactly("loaded:test.a", "unloaded:test.a", "loaded:test.a");

        service.uninstallPackage(bundleNamed("test.a"));
        assertThat(listener.events).hasSize(4).last().isEqualTo("unloaded:test.a");
        assertThat(service.getLoadedExtensions()).isEmpty();

        service.removeExtensionListener(listener);
        service.installPackage("b.jar", bundle("test.b", "1.0.0"));
        assertThat(listener.events).hasSize(4);
        assertThat(service.getLoadedExtensions()).hasSize(1);
    }

    @Test
    void listenersAreNotToldAboutExtensionsThatFailedToLoad() throws Exception {
        RecordingListener listener = new RecordingListener();
        service.addExtensionListener(listener);
        writeJar("d.jar", bundle("test.d", "1.0.0", "X-Test-Fail-Load"));
        writeJar("e.jar", bundle("test.e", "1.0.0"));

        service.start();

        assertThat(listener.events).containsExactly("loaded:test.e");
        assertThat(service.getLoadedExtensions()).extracting(l -> l.bundle().getSymbolicName()).containsExactly("test.e");

        service.destroy();
        assertThat(listener.events).containsExactly("loaded:test.e", "unloaded:test.e");
    }

    @Test
    void failingListenerDoesNotStopOthersOrTheLoading() throws Exception {
        // listeners are held weakly: keep it, or a garbage collection before the start drops it
        OsgiService.ExtensionListener failing = new OsgiService.ExtensionListener() {
            @Override
            public void extensionLoaded(Bundle bundle, ApplicationExtension extension) {
                throw new IllegalStateException("listener broke");
            }

            @Override
            public void extensionUnloaded(Bundle bundle, ApplicationExtension extension) {
            }
        };
        service.addExtensionListener(failing);
        RecordingListener listener = new RecordingListener();
        service.addExtensionListener(listener);
        writeJar("a.jar", bundle("test.a", "1.0.0"));

        service.start();

        assertThat(bundleNamed("test.a").getState()).isEqualTo(Bundle.ACTIVE);
        assertThat(listener.events).containsExactly("loaded:test.a");
        assertThat(log.errors()).anyMatch(m -> m.contains("listener broke") || m.contains("Extension listener"));
        assertThat(failing).isNotNull();
    }

    @Test
    void verifiedExtensionsAreStartedAndLeaveAReport() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));

        service.start();

        assertThat(bundleNamed("test.a").getState()).isEqualTo(Bundle.ACTIVE);
        assertThat(reportNames()).containsExactly("a.valid");
        ExtensionReport report = service.getVerificationReport(bundleNamed("test.a"));
        assertThat(report.valid()).isTrue();
        assertThat(report.text()).contains("Extension: a.jar").contains("Result: VALID");
    }

    @Test
    void invalidExtensionIsInstalledButNotStarted() throws Exception {
        writeJar("good.jar", bundle("test.good", "1.0.0"));
        writeJar("bad.jar", invalidBundle("test.bad", "1.0.0"));

        service.start();

        assertThat(bundleNamed("test.good").getState()).isEqualTo(Bundle.ACTIVE);
        assertThat(bundleNamed("test.bad").getState()).isNotEqualTo(Bundle.ACTIVE);
        assertThat(TestExtensionActivator.LOADED).containsOnlyKeys("test.good:1.0.0");
        assertThat(reportNames()).containsExactly("bad.invalid", "good.valid");
        assertThat(service.getVerificationReport(bundleNamed("test.bad")).valid()).isFalse();
        assertThat(log.errors()).anyMatch(m -> m.contains("bad.jar") && m.contains("does not exist in this version"));
    }

    @Test
    void invalidExtensionsAreListedUnlessStopped() throws Exception {
        writeJar("good.jar", bundle("test.good", "1.0.0"));
        writeJar("bad.jar", invalidBundle("test.bad", "1.0.0"));
        service.start();

        assertThat(service.getInvalidExtensions()).extracting(Bundle::getSymbolicName).containsExactly("test.bad");

        // the administrator stopped it on purpose: nothing to warn about
        Files.writeString(new File(extensions, "bad.jar.STOPPED").toPath(), "", StandardCharsets.UTF_8);
        assertThat(service.getInvalidExtensions()).isEmpty();
    }

    @Test
    void invalidUploadIsRejectedWithTheReportAndKeepsTheInstalledVersion() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        service.start();

        assertThatThrownBy(() -> service.installPackage("a.jar", invalidBundle("test.a", "2.0.0")))
                .isInstanceOf(ExtensionVerificationException.class)
                .hasMessageContaining("Result: INVALID")
                .hasMessageContaining("NoSuchClass does not exist");

        assertThat(jarNames()).containsExactly("a.jar");
        assertThat(bundleNamed("test.a").getVersion().toString()).isEqualTo("1.0.0");
        assertThat(bundleNamed("test.a").getState()).isEqualTo(Bundle.ACTIVE);
        assertThat(reportNames()).containsExactly("a.valid");
        assertThat(service.getVerificationReport(bundleNamed("test.a")).valid()).isTrue();
    }

    @Test
    void reportIsReusedWhileItIsNewerThanTheExtensionAndTheApplication() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        service.start();
        File report = new File(extensions, "a.valid");
        Files.writeString(report.toPath(), "kept", StandardCharsets.UTF_8);
        service.restart();

        assertThat(report).hasContent("kept");
        assertThat(bundleNamed("test.a").getState()).isEqualTo(Bundle.ACTIVE);

        // a report of an invalid extension is final as well: the extension is not even tried
        Files.delete(report.toPath());
        File invalid = new File(extensions, "a.invalid");
        Files.writeString(invalid.toPath(), "Result: INVALID\nnot compatible", StandardCharsets.UTF_8);
        service.restart();

        assertThat(bundleNamed("test.a").getState()).isNotEqualTo(Bundle.ACTIVE);
        assertThat(invalid).exists();
        assertThat(log.errors()).anyMatch(m -> m.contains("not compatible"));
    }

    @Test
    void reportOlderThanTheExtensionIsVerifiedAgain() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        File report = new File(extensions, "a.invalid");
        Files.writeString(report.toPath(), "Result: INVALID\nstale", StandardCharsets.UTF_8);
        Files.setLastModifiedTime(report.toPath(), java.nio.file.attribute.FileTime.fromMillis(System.currentTimeMillis() - 60_000));

        service.start();

        assertThat(bundleNamed("test.a").getState()).isEqualTo(Bundle.ACTIVE);
        assertThat(reportNames()).containsExactly("a.valid");
    }

    @Test
    void reportOlderThanTheApplicationIsVerifiedAgain() throws Exception {
        writeJar("a.jar", invalidBundle("test.a", "1.0.0"));
        service.start();
        assertThat(reportNames()).containsExactly("a.invalid");
        File report = new File(extensions, "a.invalid");
        String before = Files.readString(report.toPath());

        // a new version of the application: the extension is checked against it again
        applicationTimestamp = System.currentTimeMillis() + 60_000;
        service.restart();

        assertThat(reportNames()).containsExactly("a.invalid");
        assertThat(Files.readString(report.toPath())).isNotEqualTo(before).contains("Result: INVALID");

        // the application fits the extension again
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        applicationTimestamp = System.currentTimeMillis() + 120_000;
        service.restart();

        assertThat(reportNames()).containsExactly("a.valid");
        assertThat(bundleNamed("test.a").getState()).isEqualTo(Bundle.ACTIVE);
    }

    @Test
    void unloadingAnExtensionDeletesItsReport() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        writeJar("bad.jar", invalidBundle("test.bad", "1.0.0"));
        service.start();
        assertThat(reportNames()).containsExactly("a.valid", "bad.invalid");

        service.uninstallPackage(bundleNamed("test.bad"));
        assertThat(reportNames()).containsExactly("a.valid");

        service.uninstallPackage(bundleNamed("test.a"));
        assertThat(reportNames()).isEmpty();
        assertThat(jarNames()).isEmpty();
    }

    @Test
    void replacingAnExtensionVerifiesTheNewVersion() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        service.start();
        File report = new File(extensions, "a.valid");
        Files.writeString(report.toPath(), "old report", StandardCharsets.UTF_8);

        service.installPackage("a.jar", bundle("test.a", "1.0.1"));

        assertThat(reportNames()).containsExactly("a.valid");
        assertThat(report).content().startsWith("Extension: a.jar");
    }

    @Test
    void stoppedExtensionIsUnloadedAndStaysStoppedAfterRestart() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        writeJar("b.jar", bundle("test.b", "1.0.0"));
        service.start();
        Bundle a = bundleNamed("test.a");

        service.stopExtension(a);

        assertThat(service.isStopped(a)).isTrue();
        assertThat(new File(extensions, "a.jar.STOPPED")).exists();
        assertThat(a.getState()).isNotEqualTo(Bundle.ACTIVE);
        assertThat(TestExtensionActivator.UNLOADED).containsEntry("test.a:1.0.0", 1).doesNotContainKey("test.b:1.0.0");
        assertThat(service.getLoadedExtensions()).extracting(l -> l.bundle().getSymbolicName()).containsExactly("test.b");

        service.restart();

        assertThat(service.isStopped(bundleNamed("test.a"))).isTrue();
        assertThat(bundleNamed("test.a").getState()).isNotEqualTo(Bundle.ACTIVE);
        assertThat(bundleNamed("test.b").getState()).isEqualTo(Bundle.ACTIVE);
        assertThat(TestExtensionActivator.LOADED).containsEntry("test.a:1.0.0", 1).containsEntry("test.b:1.0.0", 2);
    }

    @Test
    void providersOfAnExtensionAreRemovedWhenItIsUnloaded() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        writeJar("b.jar", bundle("test.b", "1.0.0"));
        service.start();
        ipc.registerManuscriptProvider("test.a", "k", "A", (m, bundle, id) -> "a");
        ipc.registerChatMessageProvider("test.a", "k", "A", (m, bundle, id) -> "a");
        ipc.registerManuscriptProvider("test.b", "k", "B", (m, bundle, id) -> "b");

        service.stopExtension(bundleNamed("test.a"));

        assertThat(ipc.getManuscriptProviders().keySet()).containsExactly("test.b");
        assertThat(ipc.getChatMessageProviders()).isEmpty();
    }

    @Test
    void stoppedExtensionCanBeStartedAgain() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        service.start();
        Bundle a = bundleNamed("test.a");
        service.stopExtension(a);
        service.stopExtension(a);
        assertThat(TestExtensionActivator.UNLOADED).containsEntry("test.a:1.0.0", 1);

        service.startExtension(a);

        assertThat(service.isStopped(a)).isFalse();
        assertThat(new File(extensions, "a.jar.STOPPED")).doesNotExist();
        assertThat(a.getState()).isEqualTo(Bundle.ACTIVE);
        assertThat(TestExtensionActivator.LOADED).containsEntry("test.a:1.0.0", 2);
        assertThat(service.getLoadedExtensions()).hasSize(1);
    }

    @Test
    void extensionThatFailsToStartStaysStopped() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0", "X-Test-Fail-Load"));
        service.start();
        Bundle a = bundleNamed("test.a");
        service.stopExtension(a);

        assertThatThrownBy(() -> service.startExtension(a)).isInstanceOf(IllegalStateException.class);

        assertThat(service.isStopped(a)).isTrue();
        assertThat(a.getState()).isNotEqualTo(Bundle.ACTIVE);
    }

    @Test
    void uploadingAnExtensionStartsItAlthoughItWasStopped() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        service.start();
        service.stopExtension(bundleNamed("test.a"));

        Bundle replaced = service.installPackage("a.jar", bundle("test.a", "1.0.1"));

        assertThat(replaced.getState()).isEqualTo(Bundle.ACTIVE);
        assertThat(service.isStopped(replaced)).isFalse();
    }

    @Test
    void stoppingAndStartingNeedAnAdministrator() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        service.start();
        Bundle a = bundleNamed("test.a");
        ReflectionTestUtils.setField(service, "adminGuard", new AdminGuard() {
            @Override
            public void requireAdmin() {
                throw new SecurityException("denied");
            }
        });

        assertThatThrownBy(() -> service.stopExtension(a)).isInstanceOf(SecurityException.class);
        assertThatThrownBy(() -> service.startExtension(a)).isInstanceOf(SecurityException.class);
        assertThatThrownBy(() -> service.readLog(a, 100)).isInstanceOf(SecurityException.class);
        assertThatThrownBy(() -> service.clearLog(a)).isInstanceOf(SecurityException.class);
        assertThat(a.getState()).isEqualTo(Bundle.ACTIVE);
    }

    @Test
    void extensionLoggerWritesSlf4jFormattedLinesIntoTheLogOfTheJar() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        service.start();
        Bundle a = bundleNamed("test.a");
        org.slf4j.Logger logger = service.createLogger(a);
        org.slf4j.Logger named = service.createLogger(a, "my.logger");
        ExpectedLog mainLog = ExpectedLog.capture("extension");

        assertThat(service.readLog(a, 10_000)).isEmpty();
        logger.info("loaded {} of {}", 1, "two");
        logger.debug("hidden? {}", "no");
        logger.trace("not written");
        named.error("failed {}", "x", new IllegalStateException("boom"));

        File logFile = new File(extensions, "a.jar.log");
        assertThat(logFile).exists();
        String text = service.readLog(a, 100_000);
        assertThat(text).contains("INFO ").contains("test.a - loaded 1 of two")
                .contains("DEBUG").contains("hidden? no")
                .doesNotContain("not written")
                .contains("ERROR").contains("my.logger - failed x")
                .contains("java.lang.IllegalStateException: boom").contains("at ");
        // chained to the application log
        assertThat(mainLog.errors()).anyMatch(m -> m.contains("failed x"));
        assertThat(mainLog.entries()).anyMatch(e -> e.throwable() instanceof IllegalStateException);
        assertThat(mainLog.atLeast(ch.qos.logback.classic.Level.INFO)).anyMatch(m -> m.contains("loaded 1 of two"));
        mainLog.close();

        service.clearLog(a);
        assertThat(logFile).doesNotExist();
        assertThat(service.readLog(a, 100)).isEmpty();
    }

    @Test
    void readLogReturnsTheEndOfALargeLogFromALineStart() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        service.start();
        Bundle a = bundleNamed("test.a");
        org.slf4j.Logger logger = service.createLogger(a);
        for (int i = 0; i < 200; i++) {
            logger.info("line number {}", i);
        }

        String tail = service.readLog(a, 1000);

        assertThat(tail.length()).isLessThanOrEqualTo(1000);
        assertThat(tail).contains("line number 199").startsWith("20");
    }

    @Test
    void extensionLogIsRotatedAndDeletedWithTheExtension() throws Exception {
        writeJar("a.jar", bundle("test.a", "1.0.0"));
        service.start();
        Bundle a = bundleNamed("test.a");
        org.slf4j.Logger logger = service.createLogger(a);
        File logFile = new File(extensions, "a.jar.log");
        Files.write(logFile.toPath(), new byte[(int) ExtensionLogger.MAX_LOG_BYTES + 1]);

        logger.info("after the rotation");

        assertThat(new File(extensions, "a.jar.log.old")).exists();
        assertThat(service.readLog(a, 10_000)).contains("after the rotation");
        assertThat(logFile.length()).isLessThan(1000);

        service.stopExtension(a);
        assertThat(logFile).exists();
        service.uninstallPackage(a);

        assertThat(logFile).doesNotExist();
        assertThat(new File(extensions, "a.jar.log.old")).doesNotExist();
        assertThat(new File(extensions, "a.jar.STOPPED")).doesNotExist();
    }
}
