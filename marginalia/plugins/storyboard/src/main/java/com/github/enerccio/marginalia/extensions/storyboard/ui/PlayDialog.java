package com.github.enerccio.marginalia.extensions.storyboard.ui;

import com.github.enerccio.llm.commons.ui.widgets.ResourceStreamHandler;
import com.github.enerccio.marginalia.extensions.storyboard.logic.DialogueText;
import com.github.enerccio.marginalia.extensions.storyboard.model.Clip;
import com.github.enerccio.marginalia.extensions.storyboard.model.Scene;
import com.github.enerccio.marginalia.extensions.storyboard.model.Take;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.dom.Element;

import static com.github.enerccio.marginalia.extensions.storyboard.StoryboardLocalization.*;

/** Plays the clips of a scene one after the other; a clip without a video is a card with its text for as long as the clip is. */
class PlayDialog extends Dialog {

    /** $0 the stage, whose links are the clips. A click on the stage goes to the next clip. */
    private static final String PLAY = """
            const stage = $0;
            const video = stage.querySelector('video');
            const card = stage.querySelector('[data-card]');
            const clips = Array.from(stage.querySelectorAll('a'));
            let index = -1;
            let timer = null;
            const next = () => {
              clearTimeout(timer);
              index++;
              if (!stage.isConnected || index >= clips.length) { video.pause(); return; }
              const clip = clips[index];
              const text = () => {
                video.style.display = 'none';
                card.style.display = '';
                card.textContent = clip.dataset.text;
                timer = setTimeout(next, parseFloat(clip.dataset.seconds) * 1000);
              };
              if (!clip.hasAttribute('href')) { video.pause(); text(); return; }
              card.style.display = 'none';
              video.style.display = '';
              video.onerror = text;
              video.src = clip.href;
              video.play().catch(() => {});
            };
            video.onended = next;
            stage.onclick = next;
            next();
            """;

    PlayDialog(Scene scene) {
        setHeaderTitle(scene.title);
        setWidth("80vw");
        setHeight("85vh");
        Div stage = new Div();
        stage.addClassName(StoryboardStyles.STAGE);
        Element card = new Element("div").setAttribute("data-card", "");
        card.getClassList().add(StoryboardStyles.STAGE_CARD);
        stage.getElement().appendChild(new Element("video").setAttribute("playsinline", ""), card);
        int number = 1;
        for (Clip clip : scene.clips) {
            Element link = new Element("a").setAttribute("hidden", "").setAttribute("data-seconds", String.valueOf(clip.seconds))
                    .setAttribute("data-text", (number++ + ". " + clip.title + "\n\n" + clip.action + "\n\n" + DialogueText.write(clip.dialogue)).strip());
            Take take = clip.take();
            String file = take == null ? null : take.preview != null ? take.preview : take.full;
            if (file != null) {
                link.setAttribute("href", new ResourceStreamHandler(file));
            }
            stage.getElement().appendChild(link);
        }
        add(stage);
        stage.getElement().executeJs(PLAY, stage.getElement());
        getFooter().add(new Button(T.localized(CLOSE), e -> close()));
    }
}
