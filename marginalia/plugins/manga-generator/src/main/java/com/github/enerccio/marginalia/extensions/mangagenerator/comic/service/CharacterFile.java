package com.github.enerccio.marginalia.extensions.mangagenerator.comic.service;

import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicCharacter;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicOutfit;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.SheetState;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/** A character with the outfits and their pictures as a ZIP file: {@value #JSON}, and the pictures it names next to it. */
public final class CharacterFile {

    public static final int MAX_BYTES = 64 * 1024 * 1024;

    static final String JSON = "character.json";
    private static final String FORMAT = "marginalia-comic-character";
    private static final int VERSION = 1;
    /** Of the unpacked file: a small ZIP can hold a lot. */
    private static final long MAX_UNPACKED = 2L * MAX_BYTES;
    private static final int MAX_ENTRIES = 500;
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();

    /** Where the pictures of the book are. */
    public interface Pictures {

        byte[] read(String uuid) throws Exception;

        /** @return the uuid */
        String store(byte[] picture) throws Exception;
    }

    private static class Character {
        String format;
        int version;
        String name;
        String look;
        List<Outfit> outfits;
    }

    private static class Outfit {
        String name;
        String clothes;
        String onTheBack;
        Sheet sheet;
        Sheet back;
        /** The name of the reference picture in the ZIP. */
        String reference;
    }

    private static class Sheet {
        /** The name of the picture in the ZIP. */
        String file;
        boolean good;
        List<String> problems;
    }

    private CharacterFile() {
    }

    public static String nameOf(ComicCharacter character) {
        String name = character.name.strip().replaceAll("[\\p{Cntrl}\\\\/:*?\"<>|]+", "_");
        return (name.isBlank() ? "character" : name) + ".zip";
    }

    public static byte[] write(ComicCharacter character, Pictures pictures) throws Exception {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try (ZipOutputStream zip = new ZipOutputStream(out)) {
            Character written = new Character();
            written.format = FORMAT;
            written.version = VERSION;
            written.name = character.name;
            written.look = character.look;
            written.outfits = new ArrayList<>();
            for (ComicOutfit outfit : character.outfits) {
                String number = String.valueOf(written.outfits.size() + 1);
                Outfit one = new Outfit();
                one.name = outfit.name;
                one.clothes = outfit.clothes;
                one.onTheBack = outfit.backLook;
                one.sheet = write(zip, "sheet-" + number, outfit, false, pictures);
                one.back = write(zip, "back-" + number, outfit, true, pictures);
                if (outfit.reference != null) {
                    byte[] reference = pictures.read(outfit.reference);
                    one.reference = "reference-" + number + "." + ComicStore.extension(reference);
                    put(zip, one.reference, reference);
                }
                written.outfits.add(one);
            }
            put(zip, JSON, GSON.toJson(written).getBytes(StandardCharsets.UTF_8));
        }
        return out.toByteArray();
    }

    private static Sheet write(ZipOutputStream zip, String name, ComicOutfit outfit, boolean back, Pictures pictures) throws Exception {
        if (outfit.picture(back) == null) {
            return null;
        }
        byte[] picture = pictures.read(outfit.picture(back));
        Sheet sheet = new Sheet();
        sheet.file = name + "." + ComicStore.extension(picture);
        sheet.good = outfit.state(back).good;
        sheet.problems = outfit.state(back).problems;
        put(zip, sheet.file, picture);
        return sheet;
    }

    private static void put(ZipOutputStream zip, String name, byte[] content) throws IOException {
        zip.putNextEntry(new ZipEntry(name));
        zip.write(content);
        zip.closeEntry();
    }

    /**
     * The character of the file, with ids of its own, and its pictures stored in the book.
     *
     * @param taken the names of the characters that are there: the scripts call them by their names, so another one of the same name gets a number
     * @throws IllegalArgumentException with a text for the user when the file holds no character
     */
    public static ComicCharacter read(byte[] file, Collection<String> taken, Pictures pictures) throws Exception {
        Map<String, byte[]> entries = unpack(file);
        // somebody may have packed the folder again
        String json = entries.keySet().stream().filter(name -> (name.equals(JSON) || name.endsWith("/" + JSON)) && !name.startsWith("__MACOSX/"))
                .min(java.util.Comparator.comparingInt(String::length)).orElseThrow(CharacterFile::unknown);
        String folder = json.substring(0, json.length() - JSON.length());
        Character read;
        try {
            read = GSON.fromJson(new String(entries.get(json), StandardCharsets.UTF_8), Character.class);
        } catch (JsonParseException e) {
            throw unknown();
        }
        if (read == null || !FORMAT.equals(read.format)) {
            throw unknown();
        }
        if (read.version > VERSION) {
            throw new IllegalArgumentException(T.localized(CHARACTER_FILE_IS_NEWER));
        }
        List<Outfit> outfits = read.outfits == null ? List.of() : read.outfits.stream().filter(Objects::nonNull).toList();
        // all of it is there before the first picture is stored
        for (Outfit outfit : outfits) {
            if (outfit.reference != null && !entries.containsKey(folder + outfit.reference)) {
                throw new IllegalArgumentException(T.localized(CHARACTER_FILE_HAS_NO_PICTURE).formatted(outfit.reference));
            }
            for (Sheet sheet : new Sheet[]{outfit.sheet, outfit.back}) {
                if (sheet != null && !entries.containsKey(folder + sheet.file)) {
                    throw new IllegalArgumentException(T.localized(CHARACTER_FILE_HAS_NO_PICTURE).formatted(sheet.file));
                }
            }
        }
        ComicCharacter character = new ComicCharacter();
        character.name = free(text(read.name).strip(), taken);
        character.look = text(read.look);
        if (!outfits.isEmpty()) {
            character.outfits.clear();
        }
        for (Outfit one : outfits) {
            ComicOutfit outfit = new ComicOutfit();
            outfit.name = text(one.name);
            outfit.clothes = text(one.clothes);
            outfit.backLook = text(one.onTheBack);
            store(outfit, false, one.sheet, entries, folder, pictures);
            store(outfit, true, one.back, entries, folder, pictures);
            if (one.reference != null) {
                outfit.reference = pictures.store(entries.get(folder + one.reference));
            }
            character.outfits.add(outfit);
        }
        return character;
    }

    private static void store(ComicOutfit outfit, boolean back, Sheet sheet, Map<String, byte[]> entries, String folder, Pictures pictures) throws Exception {
        if (sheet == null) {
            return;
        }
        outfit.put(back, pictures.store(entries.get(folder + sheet.file)));
        SheetState state = outfit.state(back);
        state.good = sheet.good;
        state.problems = sheet.problems == null ? new ArrayList<>() : new ArrayList<>(sheet.problems.stream().filter(Objects::nonNull).toList());
    }

    private static String free(String name, Collection<String> taken) {
        String free = name;
        for (int number = 2; !name.isEmpty() && isIn(taken, free); number++) {
            free = name + " " + number;
        }
        return free;
    }

    private static boolean isIn(Collection<String> names, String name) {
        return names.stream().anyMatch(each -> each.strip().equalsIgnoreCase(name));
    }

    private static String text(String text) {
        return text == null ? "" : text;
    }

    private static Map<String, byte[]> unpack(byte[] file) {
        Map<String, byte[]> entries = new HashMap<>();
        long left = MAX_UNPACKED;
        try (ZipInputStream zip = new ZipInputStream(new ByteArrayInputStream(file))) {
            for (ZipEntry entry = zip.getNextEntry(); entry != null; entry = zip.getNextEntry()) {
                if (entry.isDirectory()) {
                    continue;
                }
                byte[] content = zip.readNBytes((int) Math.min(Integer.MAX_VALUE - 8, left + 1));
                left -= content.length;
                if (left < 0 || entries.size() >= MAX_ENTRIES) {
                    throw new IllegalArgumentException(T.localized(CHARACTER_FILE_IS_TOO_LARGE));
                }
                entries.put(entry.getName(), content);
            }
        } catch (IOException e) {
            throw unknown();
        }
        return entries;
    }

    private static IllegalArgumentException unknown() {
        return new IllegalArgumentException(T.localized(NO_CHARACTER_FILE));
    }
}
