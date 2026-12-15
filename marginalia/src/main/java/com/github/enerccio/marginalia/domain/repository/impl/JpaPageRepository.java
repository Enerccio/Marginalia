package com.github.enerccio.marginalia.domain.repository.impl;

import com.github.enerccio.llm.commons.domain.security.model.User;
import com.github.enerccio.llm.commons.domain.repository.impl.JpaExtendableRepository;
import com.github.enerccio.marginalia.domain.model.impl.Page;
import com.github.enerccio.marginalia.domain.repository.PageRepository;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class JpaPageRepository extends JpaExtendableRepository<Page> implements PageRepository {

    @Override
    protected Class<Page> getEntityClass() {
        return Page.class;
    }

    private static String namespaceCondition(String namespace) {
        return namespace == null ? "p.objectUuid IS NULL" : "p.objectUuid = :namespace";
    }

    private <X> TypedQuery<X> inNamespace(String select, String namespace, String rest, Class<X> type, User user) {
        TypedQuery<X> query = getEntityManager().createQuery(select + " FROM Page p WHERE p.deleted = false AND p.owner.id = :ownerId AND "
                        + namespaceCondition(namespace) + rest, type)
                .setParameter("ownerId", user.getId());
        if (namespace != null) {
            query.setParameter("namespace", namespace);
        }
        return query;
    }

    private List<Page> hydrated(List<Page> pages) throws Exception {
        for (Page page : pages) {
            hydrate(page);
        }
        return pages;
    }

    @Override
    public List<Object[]> findTitles(String namespace, User user) throws Exception {
        return inNamespace("SELECT p.id, p.title", namespace, "", Object[].class, user).getResultList();
    }

    @Override
    public List<Page> findInNamespace(String namespace, int offset, int limit, User user) throws Exception {
        return hydrated(inNamespace("SELECT p", namespace, " ORDER BY LOWER(p.title), p.id", Page.class, user)
                .setFirstResult(offset).setMaxResults(limit).getResultList());
    }

    @Override
    public List<Page> findAllInNamespace(String namespace, User user) throws Exception {
        return hydrated(inNamespace("SELECT p", namespace, " ORDER BY LOWER(p.title), p.id", Page.class, user).getResultList());
    }

    @Override
    public long countInNamespace(String namespace, User user) throws Exception {
        return inNamespace("SELECT COUNT(p)", namespace, "", Long.class, user).getSingleResult();
    }

    @Override
    public Page findRoot(String namespace, User user) throws Exception {
        List<Page> pages = inNamespace("SELECT p", namespace, " AND p.root = true ORDER BY p.id", Page.class, user)
                .setMaxResults(1).getResultList();
        return pages.isEmpty() ? null : hydrate(pages.getFirst());
    }

    @Override
    public List<Page> search(List<List<String>> likePatterns, List<String> namespaces, int limit, User user) throws Exception {
        StringBuilder query = new StringBuilder("SELECT p FROM Page p WHERE p.deleted = false AND p.owner.id = :ownerId");
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("ownerId", user.getId());
        if (namespaces != null) {
            List<String> ors = new ArrayList<>();
            // an immutable list (List.of) throws on contains(null)
            if (namespaces.stream().anyMatch(Objects::isNull)) {
                ors.add("p.objectUuid IS NULL");
            }
            List<String> uuids = namespaces.stream().filter(Objects::nonNull).toList();
            if (!uuids.isEmpty()) {
                ors.add("p.objectUuid IN :namespaces");
                parameters.put("namespaces", uuids);
            }
            if (ors.isEmpty()) {
                return List.of();
            }
            query.append(" AND (").append(String.join(" OR ", ors)).append(")");
        }
        for (int word = 0; word < likePatterns.size(); word++) {
            List<String> ors = new ArrayList<>();
            for (int variant = 0; variant < likePatterns.get(word).size(); variant++) {
                String name = "p" + word + "_" + variant;
                ors.add("p._fulltext LIKE :" + name + " ESCAPE '\\'");
                parameters.put(name, likePatterns.get(word).get(variant));
            }
            query.append(" AND (").append(String.join(" OR ", ors)).append(")");
        }
        query.append(" ORDER BY LOWER(p.title), p.id");
        TypedQuery<Page> q = getEntityManager().createQuery(query.toString(), Page.class).setMaxResults(limit);
        parameters.forEach(q::setParameter);
        return hydrated(q.getResultList());
    }

    @Override
    public List<String> findNamespaces(User user) throws Exception {
        return getEntityManager().createQuery("SELECT DISTINCT p.objectUuid FROM Page p WHERE p.deleted = false AND p.owner.id = :ownerId",
                        String.class)
                .setParameter("ownerId", user.getId())
                .getResultList();
    }

    @Override
    public int purgeBookPages(List<Long> manuscriptIds) throws Exception {
        if (manuscriptIds == null || manuscriptIds.isEmpty()) {
            return 0;
        }
        return getEntityManager().createQuery("DELETE FROM Page p WHERE p.objectUuid IN "
                        + "(SELECT m.uuid FROM Manuscript m WHERE m.id IN :ids)")
                .setParameter("ids", manuscriptIds)
                .executeUpdate();
    }
}
