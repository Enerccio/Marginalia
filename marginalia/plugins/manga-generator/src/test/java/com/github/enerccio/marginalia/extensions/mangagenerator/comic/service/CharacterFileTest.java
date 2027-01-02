package com.github.enerccio.marginalia.extensions.mangagenerator.comic.service;

import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicCharacter;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicOutfit;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

import static org.junit.jupiter.api.Assertions.*;

class CharacterFileTest {

    private static class Book implements CharacterFile.Pictures {
        final Map<String, byte[]> pictures = new HashMap<>();

        @Override
        public byte[] read(String uuid) {
            return pictures.get(uuid);
        }

        @Override
        public String store(byte[] picture) {
            String uuid = "new-" + pictures.size();
            pictures.put(uuid, picture);
            return uuid;
        }
    }

    private final Book from = new Book();
    private final Book to = new Book();

    private ComicCharacter ann() {
        from.pictures.put("sheet", new byte[]{(byte) 0x89, 1});
        from.pictures.put("back", new byte[]{(byte) 0xFF, 2});
        from.pictures.put("photo", new byte[]{(byte) 0xFF, 3});
        ComicCharacter ann = new ComicCharacter();
        ann.name = "Ann: the 1st";
        ann.look = "tall, <red> hair";
        ann.usual().clothes = "a coat";
        ComicOutfit gown = new ComicOutfit();
        gown.name = "gown";
        gown.backLook = "a bow";
        gown.sheet = "sheet";
        gown.back = "back";
        gown.reference = "photo";
        gown.sheetState.good = true;
        gown.sheetState.previous = "older";
        gown.backState.problems.add("no bow");
        ann.outfits.add(gown);
        return ann;
    }

    private static Map<String, byte[]> entries(byte[] file) throws Exception {
        Map<String, byte[]> entries = new LinkedHashMap<>();
        try (ZipInputStream zip = new ZipInputStream(new ByteArrayInputStream(file))) {
            for (ZipEntry entry = zip.getNextEntry(); entry != null; entry = zip.getNextEntry()) {
                entries.put(entry.getName(), zip.readAllBytes());
            }
        }
        return entries;
    }

    private static byte[] zip(Map<String, byte[]> entries, String folder) throws Exception {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try (ZipOutputStream zip = new ZipOutputStream(out)) {
            for (Map.Entry<String, byte[]> entry : entries.entrySet()) {
                zip.putNextEntry(new ZipEntry(folder + entry.getKey()));
                zip.write(entry.getValue());
            }
        }
        return out.toByteArray();
    }

    @Test
    void everythingComesBackWithOtherIds() throws Exception {
        ComicCharacter ann = ann();
        byte[] file = CharacterFile.write(ann, from);
        assertEquals(List.of("sheet-2.png", "back-2.jpg", "reference-2.jpg", "character.json"), List.copyOf(entries(file).keySet()));
        assertEquals("Ann_ the 1st.zip", CharacterFile.nameOf(ann));

        ComicCharacter read = CharacterFile.read(file, List.of(), to);
        assertEquals(ann.name, read.name);
        assertEquals(ann.look, read.look);
        assertNotEquals(ann.id, read.id);
        assertEquals(2, read.outfits.size());
        assertEquals("a coat", read.usual().clothes);
        assertNull(read.usual().sheet);
        ComicOutfit gown = read.outfits.getLast();
        assertNotEquals(ann.outfits.getLast().id, gown.id);
        assertEquals("gown", gown.name);
        assertEquals("a bow", gown.backLook);
        assertArrayEquals(from.pictures.get("sheet"), to.pictures.get(gown.sheet));
        assertArrayEquals(from.pictures.get("back"), to.pictures.get(gown.back));
        assertArrayEquals(from.pictures.get("photo"), to.pictures.get(gown.reference));
        assertTrue(gown.sheetState.good);
        assertNull(gown.sheetState.previous);
        assertEquals(List.of("no bow"), gown.backState.problems);
    }

    @Test
    void aNameThatIsThereGetsANumber() throws Exception {
        byte[] file = CharacterFile.write(ann(), from);
        assertEquals("Ann: the 1st 3", CharacterFile.read(file, List.of("ann: the 1st", "Ann: the 1st 2"), to).name);
    }

    @Test
    void aFolderThatWasPackedAgainIsRead() throws Exception {
        Map<String, byte[]> entries = entries(CharacterFile.write(ann(), from));
        entries.put("x.txt", new byte[0]);
        assertNotNull(CharacterFile.read(zip(entries, "Ann/"), List.of(), to).outfits.getLast().sheet);
    }

    @Test
    void otherFilesAreRefusedBeforeAPictureIsStored() throws Exception {
        assertThrows(IllegalArgumentException.class, () -> CharacterFile.read(new byte[]{1, 2, 3}, List.of(), to));
        assertThrows(IllegalArgumentException.class, () -> CharacterFile.read(zip(Map.of("a.txt", new byte[3]), ""), List.of(), to));
        for (String json : List.of("no json", "[]", "{}", "null", "{\"format\": \"marginalia-comic-character\", \"version\": 99}")) {
            assertThrows(IllegalArgumentException.class, () -> CharacterFile.read(zip(Map.of("character.json", json.getBytes(StandardCharsets.UTF_8)), ""), List.of(), to), json);
        }
        Map<String, byte[]> entries = entries(CharacterFile.write(ann(), from));
        entries.remove("back-2.jpg");
        assertThrows(IllegalArgumentException.class, () -> CharacterFile.read(zip(entries, ""), List.of(), to));
        assertTrue(to.pictures.isEmpty());
    }

    @Test
    void whatIsNotSaidIsEmpty() throws Exception {
        ComicCharacter read = CharacterFile.read(zip(Map.of("character.json", "{\"format\": \"marginalia-comic-character\", \"version\": 1, \"outfits\": [null, {}]}"
                .getBytes(StandardCharsets.UTF_8)), ""), List.of(""), to);
        assertEquals("", read.name);
        assertEquals("", read.usual().clothes);
        assertEquals(1, read.outfits.size());
    }
}
