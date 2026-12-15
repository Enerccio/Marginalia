package com.github.enerccio.marginalia.ui.components.pages;

import com.github.enerccio.llm.commons.domain.model.impl.Resource;
import com.github.enerccio.llm.commons.domain.service.ResourceService;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.server.StreamRegistration;
import com.vaadin.flow.server.StreamResource;
import com.vaadin.flow.server.VaadinSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * The images of pages in the browser: the content of an image resource of the user for an {@code Image}, and the text of a page
 * with the addresses of its images ({@code ![caption](resource:<uuid>)} becomes an address of the session the {@code Markdown}
 * can load, registered until the component that shows it is detached).
 */
@Configurable(preConstruction = true)
public class PageImages {

    private static final Pattern ADDRESS = Pattern.compile(
            "\\(\\s*resource:([0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12})\\s*\\)");

    @Autowired
    private ResourceService resourceService;

    /** The image of the current user, {@code null} when there is none with the uuid. */
    public Resource find(String uuid) {
        try {
            return resourceService.findImage(uuid);
        } catch (Exception e) {
            return null;
        }
    }

    /** The content of the image for an {@code Image} or a registration; named by the uuid, so its address is plain. */
    public StreamResource stream(Resource image) {
        StreamResource stream = new StreamResource(image.getUuid(), () -> {
            try {
                return new ByteArrayInputStream(resourceService.getResourceData(image));
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        });
        stream.setContentType(image.getMimeType());
        return stream;
    }

    /**
     * The Markdown with the addresses of the user's images in place of {@code resource:<uuid>}; an unknown image stays as it is (the
     * browser shows its caption). The addresses work while the owner is attached.
     */
    public String withAddresses(String markdown, Component owner) {
        if (markdown == null || !markdown.contains("resource:")) {
            return markdown;
        }
        VaadinSession session = VaadinSession.getCurrent();
        if (session == null) {
            return markdown;
        }
        List<StreamRegistration> registrations = new ArrayList<>();
        Matcher matcher = ADDRESS.matcher(markdown);
        StringBuilder out = new StringBuilder();
        while (matcher.find()) {
            Resource image = find(matcher.group(1));
            String replacement = matcher.group();
            if (image != null) {
                StreamRegistration registration = session.getResourceRegistry().registerResource(stream(image));
                registrations.add(registration);
                replacement = "(" + registration.getResourceUri().toString() + ")";
            }
            matcher.appendReplacement(out, Matcher.quoteReplacement(replacement));
        }
        matcher.appendTail(out);
        if (!registrations.isEmpty()) {
            owner.addDetachListener(e -> {
                registrations.forEach(StreamRegistration::unregister);
                e.unregisterListener();
            });
        }
        return out.toString();
    }
}
