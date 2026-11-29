package com.github.enerccio.marginalia.domain;

import com.github.enerccio.marginalia.domain.collections.FilteringMode;
import com.github.enerccio.marginalia.domain.collections.InsertionMode;
import com.github.enerccio.llm.commons.domain.listener.ExtendableEntityListener;
import com.github.enerccio.llm.commons.domain.model.ExtendableEntity;
import com.github.enerccio.marginalia.domain.model.impl.*;
import com.github.enerccio.llm.commons.domain.model.impl.*;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.domain.service.BackupService.BackupStrategy;
import com.github.enerccio.llm.commons.domain.traits.ExtendedAttribute;
import com.github.enerccio.llm.commons.test.ExpectedLog;
import com.google.gson.JsonArray;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Serialization of {@code @ExtendedAttribute} fields and injected maps into {@code extendedContent}, without database.
 */
class ExtendableEntityListenerTest {

    private final ExtendableEntityListener listener = new ExtendableEntityListener();

    private static JsonObject stored(com.github.enerccio.llm.commons.domain.model.ExtendableEntity entity) {
        return JsonParser.parseString(new String(entity.getExtendedContent(), StandardCharsets.UTF_8)).getAsJsonObject();
    }

    private static void setStored(com.github.enerccio.llm.commons.domain.model.ExtendableEntity entity, String json) {
        entity.setExtendedContent(json.getBytes(StandardCharsets.UTF_8));
    }

    @Test
    void storesDatesAsIsoInstantInUtc() throws Exception {
        ChatMessage message = new ChatMessage();
        message.setRequest(new Date(1_700_000_000_123L));

        listener.serialize(message);

        assertThat(stored(message).get("request").getAsString()).isEqualTo("2023-11-14T22:13:20.123Z");
    }

    @Test
    void readsLegacyDatesInJvmTimeZone() throws Exception {
        ChatMessage message = new ChatMessage();
        setStored(message, "{\"request\": \"2023.11.14Z22:13:20.123\"}");

        listener.deserialize(message);

        Date expected = Date.from(LocalDateTime.of(2023, 11, 14, 22, 13, 20, 123_000_000)
                .atZone(ZoneId.systemDefault()).toInstant());
        assertThat(message.getRequest()).isEqualTo(expected);

        // saved again in the new format, same instant
        listener.serialize(message);
        assertThat(Instant.parse(stored(message).get("request").getAsString())).isEqualTo(expected.toInstant());
    }

    @Test
    void roundTripsAllSupportedTypes() throws Exception {
        Date request = new Date(1_700_000_000_123L);
        ChatMessage message = new ChatMessage();
        message.setInstructions("Write \"more\"\nwith ünïcödé ✓");
        message.setPromptTokens(123_456_789_012L);
        message.setRequest(request);

        LorebookEntry entry = new LorebookEntry();
        entry.setFilteringMode(FilteringMode.REGEX);
        entry.setInsertionMode(InsertionMode.BEFORE_USER_PROMPT);

        UserSetting setting = new UserSetting();
        setting.setStoryPartsLimit(42);

        ChatCompletionProtocol protocol = new ChatCompletionProtocol();
        protocol.setTemperature(0.75);
        protocol.setTemperatureEnabled(true);
        protocol.setTopPEnabled(false);

        listener.serialize(message);
        listener.serialize(entry);
        listener.serialize(protocol);
        listener.serialize(setting);

        ChatMessage loadedMessage = new ChatMessage();
        loadedMessage.setExtendedContent(message.getExtendedContent());
        listener.deserialize(loadedMessage);
        assertThat(loadedMessage.getInstructions()).isEqualTo("Write \"more\"\nwith ünïcödé ✓");
        assertThat(loadedMessage.getPromptTokens()).isEqualTo(123_456_789_012L);
        assertThat(loadedMessage.getRequest()).isEqualTo(request);

        UserSetting loadedSetting = new UserSetting();
        loadedSetting.setExtendedContent(setting.getExtendedContent());
        listener.deserialize(loadedSetting);
        assertThat(loadedSetting.getStoryPartsLimit()).isEqualTo(42);

        LorebookEntry loadedEntry = new LorebookEntry();
        loadedEntry.setExtendedContent(entry.getExtendedContent());
        listener.deserialize(loadedEntry);
        assertThat(loadedEntry.getFilteringMode()).isEqualTo(FilteringMode.REGEX);
        assertThat(loadedEntry.getInsertionMode()).isEqualTo(InsertionMode.BEFORE_USER_PROMPT);

        // fields declared on the abstract Protocol superclass
        ChatCompletionProtocol loadedProtocol = new ChatCompletionProtocol();
        loadedProtocol.setExtendedContent(protocol.getExtendedContent());
        listener.deserialize(loadedProtocol);
        assertThat(loadedProtocol.getTemperature()).isEqualTo(0.75);
        assertThat(loadedProtocol.getTemperatureEnabled()).isTrue();
        assertThat(loadedProtocol.getTopPEnabled()).isFalse();
        assertThat(loadedProtocol.getTopP()).isNull();
    }

    @Test
    void nullFieldsAreNotStored() throws Exception {
        Manuscript manuscript = new Manuscript();
        manuscript.setPov("first person");

        listener.serialize(manuscript);

        JsonObject root = stored(manuscript);
        assertThat(root.get("pov").getAsString()).isEqualTo("first person");
        assertThat(root.has("tense")).isFalse();
        assertThat(root.has("backupStrategy")).isFalse();
    }

    @Test
    void enumsAreStoredByName() throws Exception {
        Manuscript manuscript = new Manuscript();
        manuscript.setBackupStrategy(BackupStrategy.AFTER_N_MESSAGES);

        listener.serialize(manuscript);

        assertThat(stored(manuscript).get("backupStrategy").getAsString()).isEqualTo("AFTER_N_MESSAGES");
    }

    @Test
    void injectedMapIsStoredWithPrefix() throws Exception {
        Manuscript manuscript = new Manuscript();
        manuscript.getAttributes().addProperty("plugin.key", "value");

        listener.serialize(manuscript);

        JsonObject root = stored(manuscript);
        assertThat(root.get("attributes_plugin.key").getAsString()).isEqualTo("value");
        assertThat(root.has("attributes")).isFalse();
    }

    @Test
    void injectedMapKeepsJsonStructure() throws Exception {
        JsonObject nested = new JsonObject();
        nested.addProperty("depth", 2);
        JsonArray array = new JsonArray();
        array.add("a");
        array.add(1);
        array.add(true);

        Manuscript manuscript = new Manuscript();
        manuscript.getAttributes().add("nested", nested);
        manuscript.getAttributes().add("array", array);
        manuscript.getAttributes().addProperty("number", 1.5);
        manuscript.getAttributes().addProperty("flag", false);
        manuscript.getAttributes().add("nothing", JsonNull.INSTANCE);

        listener.serialize(manuscript);
        Manuscript loaded = new Manuscript();
        loaded.setExtendedContent(manuscript.getExtendedContent());
        listener.deserialize(loaded);

        assertThat(loaded.getAttributes()).isEqualTo(manuscript.getAttributes());
        assertThat(loaded.getAttributes().get("nothing").isJsonNull()).isTrue();
    }

    @Test
    void multipleInjectedMapsAreKeptApart() throws Exception {
        OpenAICompatible ai = new OpenAICompatible();
        ai.getAttributes().addProperty("shared", "from attributes");
        ai.getAdditionalParameters().addProperty("shared", "from parameters");
        ai.getAdditionalParameters().addProperty("top_k", 40);

        listener.serialize(ai);
        OpenAICompatible loaded = new OpenAICompatible();
        loaded.setExtendedContent(ai.getExtendedContent());
        listener.deserialize(loaded);

        assertThat(loaded.getAttributes().keySet()).containsExactly("shared");
        assertThat(loaded.getAttributes().get("shared").getAsString()).isEqualTo("from attributes");
        assertThat(loaded.getAdditionalParameters().keySet()).containsExactlyInAnyOrder("shared", "top_k");
        assertThat(loaded.getAdditionalParameters().get("shared").getAsString()).isEqualTo("from parameters");
        assertThat(loaded.getAdditionalParameters().get("top_k").getAsInt()).isEqualTo(40);
    }

    @Test
    void deserializeReplacesInjectedMap() throws Exception {
        Manuscript manuscript = new Manuscript();
        manuscript.getAttributes().addProperty("stale", true);
        setStored(manuscript, "{\"attributes_fresh\": 1}");

        listener.deserialize(manuscript);

        assertThat(manuscript.getAttributes().keySet()).containsExactly("fresh");
    }

    @Test
    void emptyContentLeavesEntityUntouched() throws Exception {
        Manuscript manuscript = new Manuscript();
        manuscript.setPov("kept");
        manuscript.getAttributes().addProperty("kept", true);

        listener.deserialize(manuscript);
        setStored(manuscript, "");
        listener.deserialize(manuscript);

        assertThat(manuscript.getPov()).isEqualTo("kept");
        assertThat(manuscript.getAttributes().has("kept")).isTrue();
    }

    @Test
    void invalidValueIsSkippedNotThrown() throws Exception {
        ChatMessage message = new ChatMessage();
        setStored(message, "{\"promptTokens\": \"not a number\", \"modelUsed\": \"ok\", \"unknownField\": 1}");

        try (ExpectedLog log = ExpectedLog.capture(ExtendableEntityListener.class)) {
            listener.deserialize(message);

            assertThat(log.errors()).singleElement().asString().contains("ChatMessage").contains("not a number");
        }

        assertThat(message.getPromptTokens()).isNull();
        assertThat(message.getModelUsed()).isEqualTo("ok");
    }

    @Test
    void invalidEnumIsSkipped() throws Exception {
        LorebookEntry entry = new LorebookEntry();
        setStored(entry, "{\"filteringMode\": \"NO_SUCH_MODE\"}");

        try (ExpectedLog log = ExpectedLog.capture(ExtendableEntityListener.class)) {
            listener.deserialize(entry);

            assertThat(log.errors()).singleElement().asString().contains("NO_SUCH_MODE");
        }

        assertThat(entry.getFilteringMode()).isEqualTo(FilteringMode.TEXT);
    }

    @Test
    void emptyStringValues() throws Exception {
        ChatMessage message = new ChatMessage();
        message.setInstructions("");

        listener.serialize(message);
        ChatMessage loaded = new ChatMessage();
        loaded.setExtendedContent(message.getExtendedContent());
        loaded.setPromptTokens(5L);
        setStored(loaded, "{\"instructions\": \"\", \"promptTokens\": \"\"}");
        listener.deserialize(loaded);

        assertThat(loaded.getInstructions()).isEmpty();
        // empty value for a non-string field is ignored
        assertThat(loaded.getPromptTokens()).isEqualTo(5L);
    }

    private static String fulltext(com.github.enerccio.llm.commons.domain.model.ExtendableEntity entity) {
        return entity.get_fulltext();
    }

    @Test
    void storesFulltextableFieldsOfColumnsAndExtendedAttributesPerLine() throws Exception {
        LorebookEntry entry = new LorebookEntry();
        entry.setName("Harbour");
        entry.setPayload("A foggy place\nwith gulls");
        entry.setComment("check the tides");

        listener.serialize(entry);

        assertThat(fulltext(entry)).isEqualTo("Harbour\nA foggy place\nwith gulls\ncheck the tides");
    }

    @Test
    void fulltextSkipsEmptyValuesAndIsNullWithoutAny() throws Exception {
        LorebookEntry entry = new LorebookEntry();
        entry.setName("Harbour");
        entry.setPayload("   ");
        listener.serialize(entry);
        assertThat(fulltext(entry)).isEqualTo("Harbour");

        entry.setName(null);
        listener.serialize(entry);
        assertThat(entry.get_fulltext()).isNull();

        // an entity without @Fulltextable fields never has it
        Tag tag = new Tag();
        tag.setValue("tag");
        listener.serialize(tag);
        assertThat(tag.get_fulltext()).isNull();
    }

    @Test
    void fulltextFollowsTheFieldsOnEverySave() throws Exception {
        Manuscript manuscript = new Manuscript();
        manuscript.setName("Saga");
        manuscript.setDescription("First");
        listener.serialize(manuscript);
        assertThat(fulltext(manuscript)).isEqualTo("Saga\nFirst");

        manuscript.setDescription("Second");
        listener.serialize(manuscript);
        assertThat(fulltext(manuscript)).isEqualTo("Saga\nSecond");

        Summary summary = new Summary();
        summary.setSummary("They sailed");
        listener.serialize(summary);
        assertThat(fulltext(summary)).isEqualTo("They sailed");

        ChatMessage message = new ChatMessage();
        message.setResponse("Once upon a time");
        listener.serialize(message);
        assertThat(fulltext(message)).isEqualTo("Once upon a time");
    }

    @Test
    void updateFulltextLeavesExtendedContentAlone() throws Exception {
        Manuscript manuscript = new Manuscript();
        manuscript.setDescription("A book");
        setStored(manuscript, "{\"description\": \"A book\", \"future\": \"kept\"}");

        listener.updateFulltext(manuscript);

        assertThat(fulltext(manuscript)).isEqualTo("A book");
        assertThat(stored(manuscript).get("future").getAsString()).isEqualTo("kept");
    }

    public static class Address {
        String city;
        List<String> lines = new ArrayList<>();
    }

    public static class Person {
        String name;
        int age;
        Address home;
        List<Address> pastAddresses = new ArrayList<>();
        Map<String, List<Integer>> scores = new LinkedHashMap<>();
    }

    public static class PojoEntity extends ExtendableEntity {
        @ExtendedAttribute(inject = true, injectPrefix = "person")
        private Person person;

        @ExtendedAttribute(inject = true, injectPrefix = "tags")
        private List<Address> tags;

        @ExtendedAttribute(inject = true, injectPrefix = "missing")
        private Person missing = new Person();
    }

    private static Address address(String city, String... lines) {
        Address a = new Address();
        a.city = city;
        a.lines.addAll(List.of(lines));
        return a;
    }

    @Test
    void injectedPojoWithNestedObjectsAndListsRoundTrips() throws Exception {
        Person person = new Person();
        person.name = "Ann";
        person.age = 33;
        person.home = address("Oslo", "Street 1", "Flat 2");
        person.pastAddresses.add(address("Bergen"));
        person.pastAddresses.add(address("Tromso", "Pier 9"));
        person.scores.put("math", List.of(1, 2, 3));

        PojoEntity entity = new PojoEntity();
        entity.person = person;
        entity.tags = List.of(address("A", "x"), address("B"));

        listener.serialize(entity);

        // object is flattened by top-level property, nested parts stay structured
        JsonObject root = stored(entity);
        assertThat(root.get("person_name").getAsString()).isEqualTo("Ann");
        assertThat(root.get("person_age").getAsInt()).isEqualTo(33);
        assertThat(root.get("person_home").getAsJsonObject().get("lines").getAsJsonArray()).hasSize(2);
        assertThat(root.get("person_pastAddresses").getAsJsonArray()).hasSize(2);
        assertThat(root.get("person_scores").getAsJsonObject().get("math").getAsJsonArray()).hasSize(3);
        // a list cannot be flattened: stored under the plain prefix
        assertThat(root.get("tags").getAsJsonArray()).hasSize(2);
        assertThat(root.has("missing_age")).isTrue();

        PojoEntity loaded = new PojoEntity();
        loaded.setExtendedContent(entity.getExtendedContent());
        listener.deserialize(loaded);

        assertThat(loaded.person).usingRecursiveComparison().isEqualTo(person);
        assertThat(loaded.person.home.lines).containsExactly("Street 1", "Flat 2");
        assertThat(loaded.person.pastAddresses).extracting(a -> a.city).containsExactly("Bergen", "Tromso");
        assertThat(loaded.person.scores.get("math")).containsExactly(1, 2, 3);
        assertThat(loaded.tags).usingRecursiveComparison().isEqualTo(entity.tags);
    }

    @Test
    void injectedPojoMissingFromContentKeepsDefault() throws Exception {
        PojoEntity entity = new PojoEntity();
        Person kept = entity.missing;
        setStored(entity, "{\"unrelated\": 1}");

        listener.deserialize(entity);

        assertThat(entity.person).isNull();
        assertThat(entity.tags).isNull();
        assertThat(entity.missing).isSameAs(kept);
    }
}
