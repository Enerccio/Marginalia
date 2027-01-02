package com.github.enerccio.marginalia.extensions.imagegenerator;

import com.github.enerccio.llm.commons.extensions.ModelReplacers;
import com.github.enerccio.marginalia.domain.service.ModelReferenceService;
import com.github.enerccio.llm.commons.extensions.UserExtensionContainer;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.llm.commons.extensions.ExtensionService;
import com.github.enerccio.llm.commons.extensions.ExtensionService.ExtendableMethodContext;
import com.github.enerccio.llm.commons.extensions.ExtensionService.ExtensionDecorator;
import com.github.enerccio.llm.commons.domain.service.NotificationService;
import com.github.enerccio.llm.commons.domain.service.OsgiService;
import com.github.enerccio.llm.commons.extensions.ExtensionHasCss;
import com.github.enerccio.marginalia.extensions.InheritedSetting;
import com.github.enerccio.marginalia.extensions.InheritedSettingRegistry;
import com.github.enerccio.llm.commons.extensions.ApplicationExtension;
import com.github.enerccio.marginalia.extensions.imagegenerator.model.ImageSettings;
import com.github.enerccio.marginalia.extensions.imagegenerator.service.*;
import com.github.enerccio.marginalia.extensions.imagegenerator.model.BackendConfig;
import com.github.enerccio.marginalia.extensions.imagegenerator.model.BackendType;
import com.github.enerccio.marginalia.extensions.httphooks.BackendException;
import com.github.enerccio.marginalia.extensions.imagegenerator.ui.ImageGeneratorDialog;
import com.github.enerccio.marginalia.extensions.imagegenerator.ui.ImageSettingsForm;
import com.github.enerccio.marginalia.extensions.imagegenerator.ui.ImageStyles;
import com.github.enerccio.marginalia.ui.dialogs.story.StoryCard;
import com.github.enerccio.llm.commons.ui.main.ApplicationEntryPoint;
import com.github.enerccio.marginalia.ui.main.Main;
import com.github.enerccio.marginalia.ui.menu.StoryMenuItem;
import com.github.enerccio.marginalia.ui.menu.StoryMenuRegistry;
import org.osgi.framework.Bundle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;

import static com.github.enerccio.marginalia.extensions.imagegenerator.ImageGeneratorLocalization.*;

/**
 * Adds <i>Generate image</i> to the menu of a part of the story: a window where the model writes the prompt, a backend (ComfyUI,
 * an OpenAI-style images API) makes the picture and the user accepts it as an image of the part.
 */
@Configurable
public class ImageGeneratorExtension implements ApplicationExtension, ExtensionHasCss {

    @Autowired
    private ModelReplacers modelReplacers;

    @Autowired
    private ModelReferenceService modelReferences;

    @Autowired
    private UserExtensionContainer userExtensions;

    private static final String MENU_ITEM_KEY = "imagegenerator.generate";

    @Autowired
    private StoryMenuRegistry menuRegistry;

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private InheritedSettingRegistry inheritedSettings;

    private static final String SETTINGS_PANEL_KEY = ImageSettings.KEY + ".settingsPanel";
    /** The sources of the notifications that the prompt is written or the image is made, see {@code NotificationService}. */
    public static final String NOTIFY_PROMPT = ImageSettings.KEY + ".prompt";
    public static final String NOTIFY_IMAGE = ImageSettings.KEY + ".image";

    private final ImageGeneratorService imageService = new ImageGeneratorService();

    @Override
    public void onExtensionLoad(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
        ImageGeneratorLog.install(parentService.createLogger(bundle));
        // the model chosen for the extension, when the user replaces it by another one
        modelReplacers.register(bundle.getSymbolicName(), new ModelReplacers.Replacer(bundle.getSymbolicName(), () -> T.localized(IMAGE_GENERATOR),
                replacement -> modelReferences.replace(replacement,
                        new ModelReferenceService.Places(Set.of(ImageSettings.KEY), Set.of("selectedAiId")))));
        notificationService.register(bundle.getSymbolicName(), new NotificationService.Source(NOTIFY_PROMPT, () -> T.localized(IMAGE_GENERATOR_WRITE_THE_PROMPT)));
        notificationService.register(bundle.getSymbolicName(), new NotificationService.Source(NOTIFY_IMAGE, () -> T.localized(IMAGE_GENERATOR_GENERATE_THE_IMAGE)));
        // the story editor loads other books into the same instance, so the book is read when the item is chosen
        menuRegistry.register(bundle.getSymbolicName(),
                StoryMenuItem.card(MENU_ITEM_KEY, l -> T.localized(GENERATE_IMAGE), (story, card) -> open(story.getCurrentManuscript(), card))
                        .icon(Solid.IMAGE::create));

        // the look of a book: a book or a folder can change what the user set in the panel
        inheritedSettings.register(bundle.getSymbolicName(),
                InheritedSetting.textArea(ImageGeneratorService.STYLE_SETTING, () -> T.localized(STYLE))
                        .group(() -> T.localized(IMAGE_GENERATOR))
                        .help(() -> T.localized(PUT_IN_FRONT_OF_EVERY_PROMPT))
                        .userValue(() -> imageService.getSettings().getStylePrefix())
                        .fallback(() -> ""));
        inheritedSettings.register(bundle.getSymbolicName(),
                InheritedSetting.textArea(ImageGeneratorService.NEGATIVE_SETTING, () -> T.localized(NEGATIVE_PROMPT))
                        .group(() -> T.localized(IMAGE_GENERATOR))
                        .help(() -> T.localized(NEGATIVE_PROMPT_HELP))
                        .userValue(() -> imageService.getSettings().getNegativePrompt())
                        .fallback(() -> ""));

        // the settings are a panel of Settings → Extension Settings; the page refreshes and saves the form (UserSettingsForm)
        userExtensions.register(bundle.getSymbolicName(),
                new UserExtensionContainer.Panel(SETTINGS_PANEL_KEY, loc -> T.localized(IMAGE_GENERATOR_SETTINGS), () -> new ImageSettingsForm(imageService)));

    }

    // --- for other extensions, by reflection: only types of the JDK ---

    /**
     * The backends of the current user another extension can draw with.
     *
     * @return for each its {@code id}, its {@code name} and {@code references}, how many reference pictures its workflow takes, and {@code lora},
     * {@code "true"} when its workflow takes a LoRA, {@code mask}, {@code "true"} when it can draw a part of a picture again, and {@code steps}, {@code "true"} when its model can
     * also add one person after the other to a picture that way
     */
    public List<Map<String, String>> imageBackends() {
        return BackendConfig.byName(imageService.getSettings().getBackends()).stream().map(backend -> Map.of("id", backend.getId(), "name", backend.getName(),
                "references", String.valueOf(backend.getType() == BackendType.COMFYUI ? WorkflowTemplate.references(backend.getWorkflow()) : 0),
                "lora", String.valueOf(backend.usesLora()),
                "mask", String.valueOf(backend.getType() == BackendType.COMFYUI && WorkflowTemplate.takesMask(backend.getWorkflow())),
                "steps", String.valueOf(backend.getType() == BackendType.COMFYUI && WorkflowTemplate.takesMask(backend.getWorkflow())
                        && WorkflowTemplate.settings(backend.getWorkflow()).steps()))).toList();
    }

    /**
     * The LoRA files a backend of the current user can use.
     *
     * @param ask true: asks the server and keeps its answer, which blocks (call it from a worker thread); false: the list it gave the last time
     * @throws IllegalStateException the server can't be asked, for example because it is not running
     */
    public List<String> imageLoras(String backendId, boolean ask) {
        BackendConfig backend = imageService.getSettings().find(backendId);
        if (backend == null || !backend.usesLora()) {
            return List.of();
        }
        if (!ask) {
            return imageService.getSettings().knownLoras(backend);
        }
        try {
            List<String> names = imageService.createBackend(backend).loras();
            imageService.rememberKnownLoras(backendId, names);
            return names;
        } catch (Exception e) {
            throw new IllegalStateException(e.getMessage(), e);
        }
    }

    /**
     * The LoRA files a backend of the current user can use, from a server that is started for the question when it is not running, as for an image.
     * Blocks, also while the GPU is waited for: call it from a worker thread.
     *
     * @param waiting what the backend waits for, empty when it does not; may be null
     * @param stop    asked while it waits
     * @throws IllegalStateException the server can't be started or asked, or it was stopped
     */
    public List<String> startForImageLoras(String backendId, Consumer<String> waiting, BooleanSupplier stop) {
        BackendConfig backend = imageService.getSettings().find(backendId);
        if (backend == null || !backend.usesLora()) {
            return List.of();
        }
        try {
            List<String> names = imageService.startForLoras(backend, cancel(waiting, stop));
            imageService.rememberKnownLoras(backendId, names);
            return names;
        } catch (Exception e) {
            throw new IllegalStateException(e.getMessage(), e);
        }
    }

    private static ImageBackend.Cancel cancel(Consumer<String> waiting, BooleanSupplier stop) {
        return new ImageBackend.Cancel() {
            @Override
            public boolean isCancelled() {
                return stop.getAsBoolean();
            }

            @Override
            public void waiting(ServerGate.Status status) {
                if (waiting != null) {
                    waiting.accept(ImageGeneratorService.waitingText(status));
                }
            }
        };
    }

    /**
     * Draws images one after the other on a backend of the current user, with the GPU lock and the requests around them taken once for all. Blocks: call it
     * from a worker thread.
     *
     * @param next    the next image, null when there is none: {@code prompt}, {@code negative}, {@code seed} (Long), {@code width}, {@code height}
     *                (Integer), {@code references} (List of byte[]), {@code lora} (the file, empty for none; without the key the one last chosen in the
     *                window of the Image Generator), {@code loraStrength} (Double) and {@code mask} (byte[]: only the white part of this picture is drawn
     *                again in the first reference picture, which has the same size); it is asked for when the image before it is there
     * @param done    gets the image, or null and what went wrong
     * @param waiting what the backend waits for, empty when it draws; may be null
     * @param stop    asked while it works
     * @throws IllegalStateException the backend is gone or can't be started
     */
    @SuppressWarnings("unchecked")
    public void drawImages(String backendId, Supplier<Map<String, Object>> next, BiConsumer<byte[], String> done, Consumer<String> waiting, BooleanSupplier stop) {
        BackendConfig backend = imageService.getSettings().find(backendId);
        if (backend == null) {
            throw new IllegalStateException(T.localized(THE_IMAGE_BACKEND_IS_GONE));
        }
        boolean[] drawn = new boolean[1];
        ImageBatch.Work work = new ImageBatch.Work() {
            @Override
            public ImageRequest next() {
                Map<String, Object> image = next.get();
                return image == null ? null : new ImageRequest((String) image.get("prompt"), (String) image.getOrDefault("negative", ""),
                        (Long) image.get("seed"), (Integer) image.get("width"), (Integer) image.get("height"), (String) image.getOrDefault("lora", backend.getLora()),
                        (Double) image.getOrDefault("loraStrength", backend.getLoraStrength()),
                        (List<byte[]>) image.getOrDefault("references", List.of()), (byte[]) image.get("mask"));
            }

            @Override
            public void done(byte[] image, BackendException error) {
                boolean valid = ImageFormats.extension(image) != null;
                drawn[0] |= valid;
                done.accept(valid ? image : null, valid ? null : error == null ? T.localized(THE_IMAGE_IS_NOT_VALID) : error.getMessage());
            }
        };
        try {
            imageService.generateAll(backend, work, cancel(waiting, stop));
        } catch (BackendException e) {
            if (!stop.getAsBoolean()) {
                throw new IllegalStateException(e.getMessage(), e);
            }
        }
        if (drawn[0] && backend.usesLora()) {
            // a server behind a gate runs only now
            try {
                imageLoras(backendId, true);
            } catch (IllegalStateException e) {
                ImageGeneratorLog.get().info("The LoRAs could not be read after the images: {}", e.getMessage());
            }
        }
    }

    private void open(Manuscript manuscript, StoryCard card) {
        if (manuscript == null || card == null || card.getMessage() == null) {
            return;
        }
        // the card takes the saved part and redraws its images (it keeps its own copy, a stale one would drop them on its next save)
        new ImageGeneratorDialog(card.getMessage(), manuscript, imageService, card::imagesChanged).open();
    }

    @Override
    public String getCss(ApplicationEntryPoint entryPoint) {
        // the window is opened from the workspace only
        return entryPoint instanceof Main ? ImageStyles.css() : null;
    }

    @Override
    public void onExtensionUnload(Bundle bundle, OsgiService osgiService, ExtensionService extensionService) {
        userExtensions.unregister(SETTINGS_PANEL_KEY);
        ImageGeneratorLog.reset();
        imageService.shutdown();
        // the settings menus that are open hide the item and it runs nothing any more
        menuRegistry.unregisterAll(bundle.getSymbolicName());
        inheritedSettings.unregisterAll(bundle.getSymbolicName());

    }
}
