package com.github.enerccio.marginalia.extensions.mangagenerator.comic.service;

import com.github.enerccio.llm.commons.domain.model.impl.Resource;
import com.github.enerccio.llm.commons.domain.service.ResourceService;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicData;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.LogDetails;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.LogEntry;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;

/**
 * The drawn pages in the attributes of the book. A change is applied to them as they are stored at that moment, in one transaction: the run and the author work on
 * them at the same time.
 */
public class ComicStore implements ComicRunner.Store, CharacterFile.Pictures {

    private final Manuscript book;
    private final ManuscriptService manuscripts;
    private final ResourceService resources;
    private final Gson gson = new Gson();

    public ComicStore(Manuscript book, ManuscriptService manuscripts, ResourceService resources) {
        this.book = book;
        this.manuscripts = manuscripts;
        this.resources = resources;
    }

    @Override
    public ComicData load() throws Exception {
        return read(manuscripts.find(book));
    }

    /** The pictures nothing names any more are deleted. */
    @Override
    public void update(Consumer<ComicData> change) throws Exception {
        Set<String> dropped = new HashSet<>();
        manuscripts.update(book, current -> {
            ComicData data = read(current);
            Set<String> before = data.pictures();
            change.accept(data);
            // the change may be tried again
            dropped.clear();
            dropped.addAll(before);
            dropped.removeAll(data.pictures());
            if (current.getAttributes() == null) {
                current.setAttributes(new JsonObject());
            }
            current.getAttributes().add(ComicData.KEY, gson.toJsonTree(data));
        });
        if (!dropped.isEmpty()) {
            resources.softDelete(dropped);
        }
    }

    private ComicData read(Manuscript current) {
        JsonObject attributes = current == null ? null : current.getAttributes();
        ComicData data = attributes != null && attributes.has(ComicData.KEY) ? gson.fromJson(attributes.get(ComicData.KEY), ComicData.class) : null;
        return data == null ? new ComicData() : data;
    }

    @Override
    public byte[] read(String uuid) throws Exception {
        Resource image = resources.findImage(uuid);
        if (image == null) {
            throw new IllegalStateException("The picture is not there any more");
        }
        return resources.getResourceData(image);
    }

    @Override
    public String store(byte[] picture) throws Exception {
        return resources.uploadImage("comic." + extension(picture), picture, Manuscript.class, book.getId()).getUuid();
    }

    @Override
    public String storeText(String json) throws Exception {
        Resource file = resources.upload("comic-log.json", json.getBytes(StandardCharsets.UTF_8), "application/json");
        return resources.link(file, Manuscript.class, book.getId()).getUuid();
    }

    /** The texts of a step, null when the file is not there any more. */
    public LogDetails details(LogEntry entry) throws Exception {
        Resource file = entry.details == null ? null : resources.findForReader(entry.details, null);
        return file == null ? null : gson.fromJson(new String(resources.getResourceData(file), StandardCharsets.UTF_8), LogDetails.class);
    }

    /** By the first bytes: a server may answer in another format than PNG, and the author uploads what they have. */
    static String extension(byte[] picture) {
        return switch (picture.length == 0 ? 0 : picture[0]) {
            case (byte) 0xFF -> "jpg";
            case 'R' -> "webp";
            case 'G' -> "gif";
            default -> "png";
        };
    }
}
