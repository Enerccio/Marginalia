package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLog;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.Monochrome;
import com.github.enerccio.marginalia.extensions.mangagenerator.ui.MangaStyles;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Input;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.server.streams.DownloadHandler;
import com.vaadin.flow.server.streams.DownloadResponse;

import java.io.ByteArrayInputStream;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/** Turns a picture into one without colours: the picture, what comes out of it, and the settings. */
class MonochromeDialog extends Dialog {

    private final byte[] picture;
    private final Image after = new Image();
    private final RadioButtonGroup<Monochrome.Look> look = new RadioButtonGroup<>(T.localized(MONOCHROME_LOOK));
    private final Slider brightness = new Slider(BRIGHTNESS, -100, 100, value -> settings().brightness = value);
    private final Slider contrast = new Slider(CONTRAST, -100, 100, value -> settings().contrast = value);
    private final Slider shades = new Slider(SHADES, Monochrome.MIN_SHADES, Monochrome.MAX_SHADES, value -> settings().shades = value);
    private final Slider dot = new Slider(DOT_SIZE, Monochrome.MIN_DOT, Monochrome.MAX_DOT, value -> settings().dot = value);
    private Monochrome settings;

    /**
     * Opens the window for a picture of the book.
     *
     * @param put gets the uuid of the new picture
     */
    static void open(ComicDialog window, String uuid, String label, Consumer<String> put) {
        try {
            byte[] picture = window.store().read(uuid);
            if (new Monochrome().convert(picture) == null) {
                throw new IllegalStateException(T.localized(PICTURE_CANT_BE_READ));
            }
            new MonochromeDialog(window, uuid, picture, label, put).open();
        } catch (Exception e) {
            window.failed(e);
        }
    }

    private MonochromeDialog(ComicDialog window, String uuid, byte[] picture, String label, Consumer<String> put) {
        this.picture = picture;
        setHeaderTitle(T.localized(TO_MONOCHROME));
        setWidth("min(96vw, 72em)");
        Monochrome last = window.data().monochrome;
        settings = last == null ? new Monochrome() : last.copy();

        Image before = ComicDialog.picture(uuid, label);
        before.addClassName(MangaStyles.COMPARED);
        after.setAlt(T.localized(MONOCHROME_PREVIEW));
        after.addClassNames(MangaStyles.PICTURE, MangaStyles.COMPARED);
        HorizontalLayout pictures = new HorizontalLayout(before, after);
        pictures.setWidthFull();
        pictures.setWrap(true);

        look.setItems(Monochrome.Look.values());
        look.setItemLabelGenerator(value -> T.localized(switch (value) {
            case GREYS -> LOOK_GREYS;
            case FLAT -> LOOK_FLAT;
            case TONES -> LOOK_TONES;
            case INK -> LOOK_INK;
        }));
        look.addValueChangeListener(e -> {
            if (e.isFromClient() && e.getValue() != null) {
                settings.look = e.getValue();
                show();
            }
        });
        HorizontalLayout sliders = new HorizontalLayout(brightness, contrast, shades, dot);
        sliders.setWrap(true);
        Span help = new Span(T.localized(TO_MONOCHROME_HELP));
        help.addClassName(CssStyles.HINT_TEXT);
        VerticalLayout content = new VerticalLayout(help, pictures, look, sliders);
        content.setPadding(false);
        add(content);

        Button reset = new Button(T.localized(RESET_TO_DEFAULT), e -> {
            settings = new Monochrome();
            show();
        });
        reset.setThemeName("tertiary");
        Button convert = new Button(T.localized(CONVERT), e -> {
            try {
                String converted = window.store().store(settings.convert(picture));
                Monochrome used = settings.copy();
                window.change(data -> data.monochrome = used);
                close();
                put.accept(converted);
            } catch (Exception ex) {
                window.failed(ex);
            }
        });
        convert.setThemeName("primary");
        getFooter().add(reset, new Button(T.localized(CANCEL), e -> close()), convert);
        show();
    }

    private Monochrome settings() {
        return settings;
    }

    private void show() {
        look.setValue(settings.look);
        brightness.show(settings.brightness);
        contrast.show(settings.contrast);
        shades.show(settings.shades);
        dot.show(settings.dot);
        shades.setVisible(settings.look == Monochrome.Look.FLAT);
        dot.setVisible(settings.look == Monochrome.Look.TONES);
        // made when the browser asks for it, so the window does not wait
        Monochrome shown = settings.copy();
        after.getElement().setAttribute("src", DownloadHandler.fromInputStream(event -> {
            try {
                byte[] converted = shown.convert(picture);
                return new DownloadResponse(new ByteArrayInputStream(converted), "preview.png", "image/png", converted.length);
            } catch (Exception e) {
                MangaGeneratorLog.get().warn("The preview failed: {}", e.getMessage(), e);
                return DownloadResponse.error(500);
            }
        }).inline());
    }

    /** A number between two others, with its name and value above. */
    private class Slider extends VerticalLayout {

        private final String name;
        private final Span label = new Span();
        private final Input input = new Input(ValueChangeMode.ON_CHANGE);

        Slider(String name, int min, int max, IntConsumer changed) {
            this.name = T.localized(name);
            input.setType("range");
            input.getElement().setAttribute("min", String.valueOf(min));
            input.getElement().setAttribute("max", String.valueOf(max));
            input.getElement().setAttribute("aria-label", this.name);
            input.addValueChangeListener(e -> {
                if (e.isFromClient()) {
                    try {
                        changed.accept(Math.clamp(Integer.parseInt(e.getValue()), min, max));
                    } catch (NumberFormatException ignored) {
                        // not from the slider
                    }
                    MonochromeDialog.this.show();
                }
            });
            add(label, input);
            setPadding(false);
            setSpacing(false);
            setWidth("auto");
        }

        void show(int value) {
            label.setText(name + ": " + value);
            input.setValue(String.valueOf(value));
        }
    }
}
