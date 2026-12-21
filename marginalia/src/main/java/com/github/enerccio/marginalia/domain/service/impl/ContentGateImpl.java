package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.service.ContentGate;
import com.github.enerccio.marginalia.domain.service.LorebookService;
import com.google.gson.JsonElement;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.*;

public class ContentGateImpl implements ContentGate {

    @Autowired
    private LorebookService lorebookService;

    @Override
    public ContentRating limitOf(AI ai) {
        if (ai == null || ai.getAttributes() == null) {
            return null;
        }
        JsonElement value = ai.getAttributes().get(AI_LIMIT_ATTRIBUTE);
        return value != null && value.isJsonPrimitive() ? ContentRating.parse(value.getAsString()) : null;
    }

    @Override
    public void setLimit(AI ai, ContentRating limit) {
        if (limit == null) {
            ai.getAttributes().remove(AI_LIMIT_ATTRIBUTE);
        } else {
            ai.getAttributes().addProperty(AI_LIMIT_ATTRIBUTE, limit.name());
        }
    }

    @Override
    public ContentRating strictest(Collection<AI> ais) {
        ContentRating limit = null;
        for (AI ai : ais) {
            limit = ContentRating.stricter(limit, limitOf(ai));
        }
        return limit;
    }

    @Override
    public List<Lorebook> visible(Lorebook root, ContentRating limit) throws Exception {
        Tree tree = tree(root);
        if (limit == null) {
            return tree.order;
        }
        Set<Long> hidden = hidden(tree, limit);
        return tree.order.stream().filter(book -> !hidden.contains(book.getId())).toList();
    }

    @Override
    public List<Lorebook> visibleTo(Lorebook root, AI ai) throws Exception {
        return visible(root, limitOf(ai));
    }

    @Override
    public Set<Long> hidden(Lorebook root, ContentRating limit) throws Exception {
        return limit == null ? Set.of() : hidden(tree(root), limit);
    }

    @Override
    public ContentRating effective(Lorebook root, Lorebook book) throws Exception {
        Tree tree = tree(root);
        for (ContentRating limit : ContentRating.values()) {
            if (!hidden(tree, limit).contains(book.getId())) {
                return limit;
            }
        }
        return ContentRating.EXPLICIT;
    }

    private record Tree(List<Lorebook> order, Map<Long, List<Lorebook>> children) {
    }

    private Tree tree(Lorebook root) throws Exception {
        List<Lorebook> order = new ArrayList<>();
        Map<Long, List<Lorebook>> children = new HashMap<>();
        if (root == null) {
            return new Tree(order, children);
        }
        Deque<Lorebook> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            Lorebook next = queue.remove();
            if (children.containsKey(next.getId())) {
                continue;
            }
            List<Lorebook> subs = lorebookService.getSubbooks(next);
            children.put(next.getId(), subs);
            order.add(next);
            queue.addAll(subs);
        }
        return new Tree(order, children);
    }

    /** The lorebooks rated above the limit and everything under them. */
    private Set<Long> hidden(Tree tree, ContentRating limit) {
        Set<Long> hidden = new HashSet<>();
        Deque<Lorebook> queue = new ArrayDeque<>();
        for (Lorebook book : tree.order) {
            if (!limit.allows(book.getRating())) {
                queue.add(book);
            }
        }
        while (!queue.isEmpty()) {
            Lorebook next = queue.remove();
            if (hidden.add(next.getId())) {
                queue.addAll(tree.children.getOrDefault(next.getId(), List.of()));
            }
        }
        return hidden;
    }
}
