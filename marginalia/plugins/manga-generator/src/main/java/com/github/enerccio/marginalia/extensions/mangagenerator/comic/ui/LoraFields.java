package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

import com.github.enerccio.llm.commons.bound.ThreadCopyRequestAttributes;
import com.github.enerccio.llm.commons.bound.ThreadCopyRequestAttributes.InRequestScope;
import com.github.enerccio.llm.commons.ui.UIPushGuard;
import com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLog;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ImageBridge;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.NumberField;
import org.springframework.web.context.request.RequestAttributes;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/** The LoRA of a backend and its strength. The files are those the server listed the last time, and asked again while the fields are open. */
class LoraFields {

    final ComboBox<String> file = new ComboBox<>();
    final NumberField strength = new NumberField(T.localized(LORA_STRENGTH));

    /** Starts the server of the backend for its list, and stops waiting for it. */
    final Button read = new Button(Solid.ROTATE.create(), _ -> start());

    private final ImageBridge images;
    private final Select<ImageBridge.Backend> backend;
    private final RequestAttributes requestAttributes = ThreadCopyRequestAttributes.create();
    private List<String> files = new ArrayList<>();
    /** The start that is waited for, null when there is none. */
    private AtomicBoolean waiting;

    LoraFields(String label, ImageBridge images, Select<ImageBridge.Backend> backend, String chosen, double chosenStrength) {
        this.images = images;
        this.backend = backend;
        file.setLabel(T.localized(label));
        file.setPlaceholder(T.localized(NO_LORA));
        file.setClearButtonVisible(true);
        file.setAllowCustomValue(true);
        file.setWidth("18em");
        // a file the list misses, or no list yet
        file.addCustomValueSetListener(e -> {
            String typed = e.getDetail().strip();
            if (!typed.isEmpty()) {
                show(files, typed);
            }
        });
        strength.setStep(0.05);
        strength.setMin(-5);
        strength.setMax(5);
        strength.setStepButtonsVisible(true);
        strength.setWidth("8em");
        strength.setValue(chosenStrength);
        read.setThemeName("tertiary icon");
        backend.addValueChangeListener(e -> {
            stop();
            load(null);
        });
        file.addDetachListener(_ -> stop());
        showWaiting(null);
        load(chosen);
    }

    /** Shows another choice for the same backend. */
    void choose(String chosen, double chosenStrength) {
        show(files, chosen);
        strength.setValue(chosenStrength);
    }

    /** Null for none. */
    String value() {
        String value = file.getValue();
        return value == null || value.isBlank() ? null : value.strip();
    }

    /** Whether the backend can use a LoRA; else what was chosen before stays. */
    boolean usable() {
        return backend.getValue() != null && backend.getValue().lora();
    }

    private void load(String chosen) {
        ImageBridge.Backend of = backend.getValue();
        file.setEnabled(usable());
        strength.setEnabled(usable());
        read.setEnabled(usable());
        showWaiting(null);
        if (!usable()) {
            show(List.of(), chosen);
            return;
        }
        List<String> known = List.of();
        try {
            known = images.loras(of.id(), false);
        } catch (Exception e) {
            MangaGeneratorLog.get().warn("Reading the LoRAs failed: {}", e.getMessage(), e);
        }
        show(known, chosen);
        UI ui = UI.getCurrent();
        if (ui != null) {
            ask(ui, of);
        }
    }

    private void ask(UI ui, ImageBridge.Backend of) {
        Thread.ofVirtual().name("manga-loras").start(() -> {
            List<String> found;
            try (InRequestScope _ = new InRequestScope(requestAttributes)) {
                found = images.loras(of.id(), true);
            } catch (Exception e) {
                // usually the server is not running: the list from before or a typed name will do
                MangaGeneratorLog.get().info("The LoRAs could not be read: {}", e.getMessage());
                return;
            }
            ui.access(() -> {
                if (of.equals(backend.getValue())) {
                    show(found, file.getValue());
                    UIPushGuard.push(ui);
                }
            });
        });
    }

    /** What is waited for, null when nothing is. */
    private void showWaiting(String text) {
        boolean works = text != null;
        read.setIcon(works ? Solid.STOP.create() : Solid.ROTATE.create());
        String tooltip = T.localized(works ? STOP : START_THE_SERVER_FOR_THE_LORAS);
        read.setTooltipText(tooltip);
        read.setAriaLabel(tooltip);
        file.setHelperText(works ? text : backend.getValue() == null ? null : T.localized(usable() ? LORA_HELP : LORA_NEEDS_A_PLACEHOLDER));
    }

    private void stop() {
        if (waiting != null) {
            waiting.set(true);
            waiting = null;
        }
    }

    private void start() {
        if (waiting != null) {
            stop();
            showWaiting(null);
            return;
        }
        ImageBridge.Backend of = backend.getValue();
        UI ui = UI.getCurrent();
        if (!usable() || ui == null) {
            return;
        }
        AtomicBoolean stopped = new AtomicBoolean();
        waiting = stopped;
        showWaiting(T.localized(READING_THE_LORAS));
        Thread.ofVirtual().name("manga-loras").start(() -> {
            List<String> found = null;
            String error = null;
            try (InRequestScope _ = new InRequestScope(requestAttributes)) {
                found = images.startForLoras(of.id(), text -> ui.access(() -> {
                    if (!stopped.get()) {
                        showWaiting(text == null || text.isEmpty() ? T.localized(READING_THE_LORAS) : text);
                        UIPushGuard.push(ui);
                    }
                }), stopped::get);
            } catch (Exception e) {
                MangaGeneratorLog.get().info("The LoRAs could not be read: {}", e.getMessage());
                error = String.valueOf(e.getMessage());
            }
            List<String> names = found;
            String message = error;
            ui.access(() -> {
                if (stopped.get()) {
                    return;
                }
                waiting = null;
                showWaiting(null);
                if (names == null) {
                    Notification.error(T.localized(THE_LORAS_COULD_NOT_BE_READ).formatted(message));
                } else {
                    show(names, file.getValue());
                }
                UIPushGuard.push(ui);
            });
        });
    }

    private void show(List<String> names, String selected) {
        List<String> items = new ArrayList<>(names);
        if (selected != null && !items.contains(selected)) {
            items.add(selected);
        }
        items.sort(String.CASE_INSENSITIVE_ORDER);
        files = items;
        file.setItems(items);
        file.setValue(selected);
    }
}
