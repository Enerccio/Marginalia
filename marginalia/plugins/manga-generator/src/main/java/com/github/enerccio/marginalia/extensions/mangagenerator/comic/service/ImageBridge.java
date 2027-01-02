package com.github.enerccio.marginalia.extensions.mangagenerator.comic.service;

import com.github.enerccio.llm.commons.domain.service.OsgiService;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/**
 * The way to the Image Generator, whose backends draw the pages. It is another bundle that can be missing, stopped or loaded later, so it is found among the loaded
 * extensions at every call by the name of its class and called by reflection, with types of the JDK only.
 */
public class ImageBridge {

    static final String EXTENSION = "com.github.enerccio.marginalia.extensions.imagegenerator.ImageGeneratorExtension";

    /** A backend of the user; {@code references} is how many reference pictures it takes, {@code lora} whether it takes a LoRA, {@code mask}
     * whether it can draw a part of a picture again, {@code steps} whether its model can add one person after the other to a picture. */
    public record Backend(String id, String name, int references, boolean lora, boolean mask, boolean steps) {
    }

    private final OsgiService osgiService;

    public ImageBridge(OsgiService osgiService) {
        this.osgiService = osgiService;
    }

    /** The backends of the current user, none without the Image Generator. */
    @SuppressWarnings("unchecked")
    public List<Backend> backends() throws Exception {
        Object generator = generator();
        if (generator == null) {
            return List.of();
        }
        return ((List<Map<String, String>>) call(generator, "imageBackends", new Class<?>[0])).stream()
                .map(backend -> new Backend(backend.get("id"), backend.get("name"), Integer.parseInt(backend.get("references")), Boolean.parseBoolean(backend.get("lora")), Boolean.parseBoolean(backend.get("mask")),
                        Boolean.parseBoolean(backend.get("steps")))).toList();
    }

    public Backend backend(String id) throws Exception {
        return id == null ? null : backends().stream().filter(backend -> backend.id().equals(id)).findFirst().orElse(null);
    }

    /** The LoRA files of the backend: those it listed the last time, or asked now, which blocks and fails while the server is not running. */
    @SuppressWarnings("unchecked")
    public List<String> loras(String backend, boolean ask) throws Exception {
        Object generator = generator();
        return generator == null ? List.of() : (List<String>) call(generator, "imageLoras", new Class<?>[]{String.class, boolean.class}, backend, ask);
    }

    /**
     * The LoRA files of the backend, whose server is started for the question when it is not running. Blocks.
     *
     * @param waiting what the backend waits for, empty when it does not
     */
    @SuppressWarnings("unchecked")
    public List<String> startForLoras(String backend, Consumer<String> waiting, BooleanSupplier stop) throws Exception {
        Object generator = generator();
        return generator == null ? List.of() : (List<String>) call(generator, "startForImageLoras", new Class<?>[]{String.class, Consumer.class, BooleanSupplier.class},
                backend, waiting, stop);
    }

    /**
     * Draws one picture after the other on the backend, see {@code ImageGeneratorExtension.drawImages}. Blocks.
     *
     * @param lora the file, empty for none, null for the one last chosen for the backend in the window of the Image Generator, with its own strength
     */
    public void draw(String backend, String lora, double loraStrength, Supplier<ComicRunner.Picture> next, BiConsumer<byte[], String> done, Consumer<String> waiting, BooleanSupplier stop) throws Exception {
        Object generator = generator();
        if (generator == null) {
            throw new IllegalStateException(T.localized(THE_IMAGE_GENERATOR_IS_NEEDED));
        }
        Supplier<Map<String, Object>> images = () -> {
            ComicRunner.Picture picture = next.get();
            if (picture == null) {
                return null;
            }
            Map<String, Object> image = new HashMap<>(Map.of("prompt", picture.prompt(), "seed", picture.seed(), "width", picture.width(), "height", picture.height(),
                    "references", picture.references()));
            if (lora != null) {
                image.put("lora", lora);
                image.put("loraStrength", loraStrength);
            }
            if (picture.mask() != null) {
                image.put("mask", picture.mask());
            }
            return image;
        };
        call(generator, "drawImages", new Class<?>[]{String.class, Supplier.class, BiConsumer.class, Consumer.class, BooleanSupplier.class}, backend, images, done,
                waiting, stop);
    }

    private static Object call(Object generator, String name, Class<?>[] types, Object... arguments) throws Exception {
        try {
            return generator.getClass().getMethod(name, types).invoke(generator, arguments);
        } catch (NoSuchMethodException e) {
            throw new IllegalStateException(T.localized(THE_IMAGE_GENERATOR_IS_NEEDED), e);
        } catch (InvocationTargetException e) {
            throw e.getCause() instanceof Exception cause ? cause : e;
        }
    }

    private Object generator() {
        return osgiService == null ? null : osgiService.getLoadedExtensions().stream().map(OsgiService.LoadedExtension::extension)
                .filter(extension -> EXTENSION.equals(extension.getClass().getName())).findFirst().orElse(null);
    }
}
