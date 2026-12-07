package com.github.enerccio.marginalia.extensions.reviewer.ui.thread;

import com.github.enerccio.marginalia.extensions.reviewer.thread.RedditThread;
import com.github.enerccio.marginalia.extensions.reviewer.thread.ThreadComment;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Html;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.NativeButton;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.markdown.Markdown;
import org.apache.commons.lang3.StringUtils;

import java.util.HashMap;
import java.util.Map;

import static com.github.enerccio.marginalia.extensions.reviewer.ReviewerLocalization.*;

/**
 * A thread drawn like a forum page: the post, then the comments nested under their parents. Only the names, scores,
 * flairs and texts come from the model; the avatars, the times and the buttons are made up here (the times from the
 * ids, so they stay the same when the thread is opened again). Only the collapse buttons do something.
 */
public class ThreadView extends Div {

    private static final String UP = "<svg viewBox='0 0 24 24'><path d='M12 4 L4 13 H9 V20 H15 V13 H20 Z'/></svg>";
    private static final String DOWN = "<svg viewBox='0 0 24 24'><path d='M12 20 L4 11 H9 V4 H15 V11 H20 Z'/></svg>";
    private static final String BUBBLE = "<svg viewBox='0 0 24 24'><path d='M4 5 H20 V16 H11 L7 20 V16 H4 Z'/></svg>";
    private static final String SHARE = "<svg viewBox='0 0 24 24'><path d='M14 5 L21 12 L14 19 V15 C8 15 5 17 3 20 C4 13 8 10 14 9 Z'/></svg>";
    private static final String AWARD = "<svg viewBox='0 0 24 24'><circle cx='12' cy='9' r='6'/><path d='M8.5 14 L7 21 L12 18.5 L17 21 L15.5 14'/></svg>";

    private final Div comments = new Div();
    private final Map<Integer, Div> children = new HashMap<>();
    private final Map<Integer, Long> ages = new HashMap<>();
    private Span commentCount;
    private boolean postShown;
    private long postAge;

    public ThreadView() {
        addClassName(ThreadStyles.THREAD);
    }

    /** Draws the thread again from the start; the comments of {@code highlightBatch} are marked as new (-1: none). */
    public void show(RedditThread thread, int highlightBatch) {
        removeAll();
        comments.removeAll();
        children.clear();
        ages.clear();
        postShown = false;
        sync(thread, highlightBatch);
    }

    /**
     * Adds what is not drawn yet: the post once it is written, the comments that are new. The comments that are drawn
     * stay as they are, so a thread that is being written grows without blinking.
     */
    public void sync(RedditThread thread, int highlightBatch) {
        if (!thread.hasPost()) {
            return;
        }
        if (!postShown) {
            postAge = 20 + Avatars.hash(thread.getTitle()) % 400 + Math.max(0, (System.currentTimeMillis() - thread.getCreated()) / 60_000);
            add(post(thread), comments);
            postShown = true;
        }
        for (ThreadComment comment : thread.getComments()) {
            if (ages.containsKey(comment.getId())) {
                continue;
            }
            long parentAge = comment.getParent() != 0 && ages.containsKey(comment.getParent()) ? ages.get(comment.getParent()) : postAge;
            double share = 0.2 + 0.75 * ((Avatars.hash(thread.getTitle() + "#" + comment.getId()) % 1000) / 1000.0);
            long age = Math.round(parentAge * share / (1 + comment.getBatch()));
            ages.put(comment.getId(), age);
            Div view = comment(thread, comment, age, comment.getBatch() == highlightBatch);
            Div parent = comment.getParent() != 0 ? children.get(comment.getParent()) : null;
            (parent != null ? parent : comments).add(view);
        }
        commentCount.setText(String.valueOf(thread.getComments().size()));
    }

    private Component post(RedditThread thread) {
        Div post = new Div();
        post.addClassName(ThreadStyles.POST);

        Image icon = new Image(Avatars.subredditUri(thread.getSubreddit()), "");
        icon.addClassNames(ThreadStyles.AVATAR, ThreadStyles.AVATAR_LARGE);
        Span subreddit = new Span("r/" + thread.getSubreddit());
        subreddit.addClassName(ThreadStyles.SUBREDDIT);
        Div where = new Div(subreddit, new Span("•"), new Span(ago(postAge)));
        where.addClassName(ThreadStyles.META);
        Span author = new Span("u/" + thread.getAuthor());
        Div who = new Div(author);
        who.addClassName(ThreadStyles.META);
        Div lines = new Div(where, who);
        Div meta = new Div(icon, lines);
        meta.addClassName(ThreadStyles.META);

        Div title = new Div(thread.getTitle());
        title.addClassName(ThreadStyles.TITLE);
        post.add(meta, title);
        if (StringUtils.isNotBlank(thread.getFlair())) {
            post.add(flair(thread.getFlair()));
        }
        if (StringUtils.isNotBlank(thread.getBody())) {
            Markdown body = new Markdown(thread.getBody());
            body.addClassName(ThreadStyles.BODY);
            post.add(body);
        }

        commentCount = new Span("0");
        Div actions = new Div(score(thread.getKarma(), true), pill(true, BUBBLE, commentCount), pill(true, SHARE, new Span(T.localized(SHARE_ACTION))));
        actions.addClassName(ThreadStyles.ACTIONS);
        post.add(actions);
        return post;
    }

    private Div comment(RedditThread thread, ThreadComment comment, long age, boolean highlight) {
        Div view = new Div();
        view.addClassName(ThreadStyles.COMMENT);

        Image avatar = new Image(Avatars.dataUri(comment.getUsername()), "");
        avatar.addClassName(ThreadStyles.AVATAR);
        Div line = new Div();
        line.addClassName(ThreadStyles.LINE);
        line.addClickListener(e -> toggle(view));
        Div rail = new Div(avatar, line);
        rail.addClassName(ThreadStyles.RAIL);

        Span user = new Span(comment.getUsername());
        user.addClassName(ThreadStyles.USER);
        Div meta = new Div(user);
        meta.addClassName(ThreadStyles.META);
        if (comment.getUsername().equalsIgnoreCase(thread.getAuthor())) {
            Span op = new Span("OP");
            op.addClassName(ThreadStyles.OP);
            meta.add(op);
        }
        meta.add(new Span("•"), new Span(ago(age)));
        if (StringUtils.isNotBlank(comment.getFlair())) {
            meta.add(flair(comment.getFlair()));
        }
        if (highlight) {
            view.addClassName(ThreadStyles.NEW);
            Span badge = new Span(T.localized(NEW_COMMENT));
            badge.addClassName(ThreadStyles.NEW_BADGE);
            meta.add(badge);
        }

        Markdown body = new Markdown(comment.getBody());
        body.addClassName(ThreadStyles.BODY);

        NativeButton collapse = new NativeButton("−");
        collapse.addClassName(ThreadStyles.COLLAPSE);
        collapse.addClickListener(e -> toggle(view));
        Div actions = new Div(collapse, score(comment.getKarma(), false), pill(false, BUBBLE, new Span(T.localized(REPLY_ACTION))),
                pill(false, AWARD, new Span(T.localized(AWARD_ACTION))), pill(false, SHARE, new Span(T.localized(SHARE_ACTION))),
                pill(false, null, new Span("…")));
        actions.addClassName(ThreadStyles.ACTIONS);

        Div replies = new Div();
        replies.addClassName(ThreadStyles.CHILDREN);
        children.put(comment.getId(), replies);

        Div main = new Div(meta, body, actions, replies);
        main.addClassName(ThreadStyles.MAIN);
        view.add(rail, main);
        return view;
    }

    private static void toggle(Div comment) {
        boolean collapsed = !comment.hasClassName(ThreadStyles.COLLAPSED);
        comment.setClassName(ThreadStyles.COLLAPSED, collapsed);
        comment.getChildren().filter(Div.class::isInstance).flatMap(Component::getChildren)
                .filter(c -> c.getElement().getClassList().contains(ThreadStyles.ACTIONS)).flatMap(Component::getChildren)
                .filter(NativeButton.class::isInstance).map(NativeButton.class::cast).findFirst()
                .ifPresent(button -> button.setText(collapsed ? "+" : "−"));
    }

    private static Span flair(String text) {
        Span flair = new Span(text);
        flair.addClassName(ThreadStyles.FLAIR);
        return flair;
    }

    private static Span score(int karma, boolean filled) {
        Span value = new Span(String.valueOf(karma));
        Span pill = pill(filled, UP, value);
        pill.add(new Html("<span>" + DOWN + "</span>"));
        if (karma < 0) {
            pill.addClassName(ThreadStyles.SCORE_NEGATIVE);
        }
        return pill;
    }

    private static Span pill(boolean filled, String icon, Span text) {
        Span pill = new Span();
        pill.addClassName(ThreadStyles.PILL);
        if (filled) {
            pill.addClassName(ThreadStyles.PILL_FILLED);
        }
        if (icon != null) {
            pill.add(new Html("<span>" + icon + "</span>"));
        }
        pill.add(text);
        return pill;
    }

    /** How long ago, in the units a forum shows. */
    static String ago(long minutes) {
        if (minutes < 1) {
            return T.localized(JUST_NOW);
        }
        if (minutes < 60) {
            return T.localized(MINUTES_AGO).formatted(minutes);
        }
        if (minutes < 60 * 24) {
            return T.localized(HOURS_AGO).formatted(minutes / 60);
        }
        return T.localized(DAYS_AGO).formatted(minutes / (60 * 24));
    }
}
