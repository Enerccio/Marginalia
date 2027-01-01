package com.github.enerccio.marginalia.extensions.imagegenerator.service;

import com.github.enerccio.marginalia.extensions.httphooks.BackendException;
import com.google.gson.*;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Fills the placeholders of a ComfyUI workflow: {@code {{prompt}}}, {{negative}}, {{seed}}, {{width}}, {{height}}, {{lora}} and
 * {{lora_strength}}. Text is put into the parsed workflow, so quotes and line breaks in a prompt can't break the JSON; a number placeholder can
 * stand alone ({@code "seed": {{seed}}}) or be a whole string ({@code "seed": "{{seed}}"}), both give a number.
 * <p>
 * Without a LoRA, every node with an input that is just {@code {{lora}}} (a LoRA loader) is taken out of the graph: what used its outputs
 * gets what went into it (output 0 the {@code model} input, output 1 the {@code clip} input).
 * <p>
 * {@code {{image1}}}, {@code {{image2}}}... are the names of the reference pictures of the request. Without a picture for a number, every node with an
 * input that is just that placeholder (a LoadImage) is taken out, with the nodes that only prepare it (their {@code image}, {@code images} or
 * {@code pixels} input came from it), and the inputs that used them are left out.
 * <p>
 * With a mask only a part of the first picture is drawn again. The workflow needs nothing for it: its empty latent (the canvas) becomes the first picture,
 * encoded with the VAE of the decoder, with the mask on its noise.
 * <p>
 * The workflow can say what its model needs, see {@link WorkflowSettings}. When it is drawn larger than asked for, {@code {{picture_width}}} and
 * {@code {{picture_height}}} are the size that was asked for.
 */
public final class WorkflowTemplate {

    /** The placeholder that names the LoRA; workflows with it get the LoRA choice in the window. */
    public static final String LORA = "{{lora}}";

    private static final Pattern BARE_NUMBER = Pattern.compile("(?<!\")\\{\\{\\s*(seed|width|height|picture_width|picture_height|lora_strength)\\s*}}(?!\")");
    private static final Pattern WHOLE_NUMBER = Pattern.compile("^\\s*\\{\\{\\s*(seed|width|height|picture_width|picture_height|lora_strength)\\s*}}\\s*$");
    private static final Pattern WHOLE_LORA = Pattern.compile("^\\s*\\{\\{\\s*lora\\s*}}\\s*$");
    private static final Pattern ANY_LORA = Pattern.compile("\\{\\{\\s*lora\\s*}}");
    private static final Pattern TEXT = Pattern.compile("\\{\\{\\s*(prompt|negative|seed|width|height|picture_width|picture_height|lora|lora_strength|image[1-9])\\s*}}");
    private static final Pattern WHOLE_IMAGE = Pattern.compile("^\\s*\\{\\{\\s*image([1-9])\\s*}}\\s*$");
    private static final Pattern ANY_IMAGE = Pattern.compile("\\{\\{\\s*image([1-9])\\s*}}");
    /** The inputs that make a node a step between a picture and what uses it. */
    private static final Set<String> PICTURE_INPUTS = Set.of("image", "images", "pixels");
    /** The input that takes the place of an output of a bypassed LoRA loader, by the index of the output. */
    private static final List<String> PASS_THROUGH = List.of("model", "clip");

    private static final Pattern EMPTY_LATENT = Pattern.compile("Empty\\w*Latent\\w*");
    private static final String MASK_NODE = "marginalia_mask";
    private static final String ENCODED_NODE = "marginalia_encoded";

    /** Numbers to look at a workflow without a request. */
    private static final Map<String, Number> PROBE = Map.of("seed", 0, "width", 0, "height", 0, "picture_width", 0, "picture_height", 0, "lora_strength", 0);

    private static final Gson GSON = new Gson();

    private WorkflowTemplate() {
    }

    /** Whether the workflow has the LoRA placeholder. */
    public static boolean usesLora(String workflow) {
        return workflow != null && ANY_LORA.matcher(workflow).find();
    }

    /**
     * @return the workflow as a JSON object ready to be posted as {@code prompt}
     * @throws BackendException when the workflow is not a JSON object, or a LoRA loader without a LoRA can't be taken out
     */
    public static JsonObject fill(String workflow, ImageRequest request) throws BackendException {
        return fill(workflow, request, List.of());
    }

    /** How many reference pictures the workflow takes: the highest number of its {@code {{imageN}}}, 0 for none. */
    public static int references(String workflow) {
        return workflow == null ? 0 : ANY_IMAGE.matcher(workflow).results().mapToInt(m -> Integer.parseInt(m.group(1))).max().orElse(0);
    }

    /** What the workflow says about its model; {@link WorkflowSettings#NONE} when it says nothing or can't be read. */
    public static WorkflowSettings settings(String workflow) {
        try {
            return WorkflowSettings.of(read(workflow, PROBE).get(WorkflowSettings.KEY));
        } catch (BackendException e) {
            return WorkflowSettings.NONE;
        }
    }

    /** Whether a part of a picture can be drawn again with the workflow. */
    public static boolean takesMask(String workflow) {
        try {
            JsonObject root = parse(workflow, PROBE);
            return withMask(root, "mask") != null;
        } catch (BackendException e) {
            return false;
        }
    }

    /** @param pictures the names of the uploaded reference pictures, in order */
    public static JsonObject fill(String workflow, ImageRequest request, List<String> pictures) throws BackendException {
        return fill(workflow, request, pictures, null);
    }

    /** @param mask the name of the uploaded mask, null to draw a new picture */
    public static JsonObject fill(String workflow, ImageRequest request, List<String> pictures, String mask) throws BackendException {
        WorkflowSettings settings = settings(workflow);
        int[] size = settings.size(request.width(), request.height());
        Map<String, Number> numbers = Map.of("seed", request.seed(), "width", size[0], "height", size[1], "picture_width", request.width(),
                "picture_height", request.height(), "lora_strength", request.loraStrength());
        JsonObject root = parse(workflow, numbers);
        if (!request.hasLora()) {
            root = bypassLoras(root);
        }
        if (pictures.size() > references(workflow)) {
            throw new BackendException("The workflow takes " + references(workflow) + " reference pictures ({{image1}}...), not " + pictures.size());
        }
        if (pictures.size() < settings.minPictures()) {
            throw new BackendException("The model of this workflow can't draw without a reference picture (at least " + settings.minPictures() + "): choose another one for this picture");
        }
        if (mask != null) {
            root = pictures.isEmpty() ? null : withMask(root, mask);
            if (root == null) {
                throw new BackendException("To draw a part of a picture again, the workflow needs {{image1}}, an empty latent and a VAEDecode");
            }
        }
        return (JsonObject) walk(withoutMissingPictures(root, pictures.size()), settings.prompt(request.prompt(), pictures.size()), request, numbers, pictures);
    }

    /** The nodes of the workflow. */
    private static JsonObject parse(String workflow, Map<String, Number> numbers) throws BackendException {
        JsonObject root = read(workflow, numbers);
        // some tools export {"prompt": {...}}
        if (root.has("prompt") && root.get("prompt").isJsonObject() && !root.getAsJsonObject("prompt").has("class_type")) {
            root = root.getAsJsonObject("prompt");
        }
        root.remove(WorkflowSettings.KEY);
        return root;
    }

    private static JsonObject read(String workflow, Map<String, Number> numbers) throws BackendException {
        if (workflow == null || workflow.isBlank()) {
            throw new BackendException("The backend has no workflow");
        }
        String prepared = BARE_NUMBER.matcher(workflow).replaceAll(m -> Matcher.quoteReplacement(String.valueOf(numbers.get(m.group(1)))));
        JsonElement parsed;
        try {
            parsed = GSON.fromJson(prepared, JsonElement.class);
        } catch (JsonParseException e) {
            throw new BackendException("The workflow is not valid JSON: " + e.getMessage(), e);
        }
        if (parsed == null || !parsed.isJsonObject()) {
            throw new BackendException("The workflow must be a JSON object (Save (API Format) in ComfyUI)");
        }
        if (parsed.getAsJsonObject().has("nodes") && !parsed.getAsJsonObject().has("prompt")) {
            throw new BackendException("This is the editor format of the workflow; export it with Save (API Format)");
        }
        return parsed.getAsJsonObject();
    }

    // --- only a part of the first picture ---

    /** @return the workflow that starts from the first picture instead of the empty latent; null when something it needs is missing */
    private static JsonObject withMask(JsonObject root, String mask) {
        String picture = null;
        JsonElement vae = null;
        Set<String> canvases = new HashSet<>();
        for (Map.Entry<String, JsonElement> node : root.entrySet()) {
            JsonObject inputs = inputs(node.getValue());
            JsonElement type = inputs == null ? null : node.getValue().getAsJsonObject().get("class_type");
            if (type == null || !type.isJsonPrimitive()) {
                continue;
            }
            if (inputs.entrySet().stream().anyMatch(input -> isPicture(input.getValue(), 1))) {
                picture = node.getKey();
            } else if (EMPTY_LATENT.matcher(type.getAsString()).matches()) {
                canvases.add(node.getKey());
            } else if (type.getAsString().startsWith("VAEDecode") && isLink(inputs.get("vae"))) {
                vae = inputs.get("vae");
            }
        }
        if (picture == null || vae == null || canvases.isEmpty()) {
            return null;
        }
        JsonObject result = root.deepCopy();
        JsonObject load = new JsonObject();
        load.addProperty("image", mask);
        load.addProperty("channel", "red");
        result.add(MASK_NODE, node("LoadImageMask", load));
        JsonObject encode = new JsonObject();
        encode.add("pixels", link(picture));
        encode.add("vae", vae.deepCopy());
        result.add(ENCODED_NODE, node("VAEEncode", encode));
        for (String canvas : canvases) {
            JsonObject masked = new JsonObject();
            masked.add("samples", link(ENCODED_NODE));
            masked.add("mask", link(MASK_NODE));
            result.add(canvas, node("SetLatentNoiseMask", masked));
        }
        return result;
    }

    private static JsonObject node(String type, JsonObject inputs) {
        JsonObject node = new JsonObject();
        node.addProperty("class_type", type);
        node.add("inputs", inputs);
        return node;
    }

    private static JsonArray link(String node) {
        JsonArray link = new JsonArray();
        link.add(node);
        link.add(0);
        return link;
    }

    private static boolean isPicture(JsonElement value, int number) {
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isString()) {
            return false;
        }
        Matcher matcher = WHOLE_IMAGE.matcher(value.getAsString());
        return matcher.matches() && Integer.parseInt(matcher.group(1)) == number;
    }

    // --- fewer pictures than places for them ---

    private static JsonObject withoutMissingPictures(JsonObject root, int pictures) {
        Set<String> gone = new HashSet<>();
        boolean more = true;
        while (more) {
            more = false;
            for (Map.Entry<String, JsonElement> node : root.entrySet()) {
                JsonObject inputs = inputs(node.getValue());
                if (inputs != null && inputs.entrySet().stream().anyMatch(input -> isMissingPicture(input.getValue(), pictures)
                        || PICTURE_INPUTS.contains(input.getKey()) && isLink(input.getValue()) && gone.contains(linkNode(input.getValue())))) {
                    more |= gone.add(node.getKey());
                }
            }
        }
        if (gone.isEmpty()) {
            return root;
        }
        JsonObject result = root.deepCopy();
        gone.forEach(result::remove);
        for (Map.Entry<String, JsonElement> node : result.entrySet()) {
            JsonObject inputs = inputs(node.getValue());
            if (inputs != null) {
                inputs.entrySet().removeIf(input -> isLink(input.getValue()) && gone.contains(linkNode(input.getValue())));
            }
        }
        return result;
    }

    private static boolean isMissingPicture(JsonElement value, int pictures) {
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isString()) {
            return false;
        }
        Matcher matcher = WHOLE_IMAGE.matcher(value.getAsString());
        return matcher.matches() && Integer.parseInt(matcher.group(1)) > pictures;
    }

    // --- no LoRA: the loaders leave the graph ---

    private static JsonObject bypassLoras(JsonObject root) throws BackendException {
        Set<String> loaders = new HashSet<>();
        for (Map.Entry<String, JsonElement> node : root.entrySet()) {
            JsonObject inputs = inputs(node.getValue());
            if (inputs != null && inputs.entrySet().stream().anyMatch(i -> isWholeLora(i.getValue()))) {
                loaders.add(node.getKey());
            }
        }
        if (loaders.isEmpty()) {
            return root;
        }
        JsonObject result = new JsonObject();
        for (Map.Entry<String, JsonElement> node : root.entrySet()) {
            if (loaders.contains(node.getKey())) {
                continue;
            }
            JsonObject copy = node.getValue().deepCopy().getAsJsonObject();
            JsonObject inputs = inputs(copy);
            if (inputs != null) {
                for (Map.Entry<String, JsonElement> input : inputs.entrySet()) {
                    if (isLink(input.getValue()) && loaders.contains(linkNode(input.getValue()))) {
                        input.setValue(resolve(root, loaders, input.getValue().getAsJsonArray(), node.getKey()));
                    }
                }
            }
            result.add(node.getKey(), copy);
        }
        return result;
    }

    /** What a link to a bypassed loader stands for: the input of the loader, followed through chained loaders. */
    private static JsonArray resolve(JsonObject root, Set<String> loaders, JsonArray link, String user) throws BackendException {
        JsonArray current = link;
        Set<String> seen = new HashSet<>();
        while (isLink(current) && loaders.contains(linkNode(current))) {
            String loader = linkNode(current);
            if (!seen.add(loader)) {
                throw new BackendException("The LoRA nodes of the workflow form a loop");
            }
            int output = current.get(1).getAsInt();
            JsonObject inputs = inputs(root.get(loader));
            JsonElement source = output >= 0 && output < PASS_THROUGH.size() && inputs != null ? inputs.get(PASS_THROUGH.get(output)) : null;
            if (!isLink(source)) {
                throw new BackendException("Without a LoRA, node " + loader + " can't be left out: node " + user
                        + " uses its output " + output + ", which has no '" + (output >= 0 && output < PASS_THROUGH.size()
                        ? PASS_THROUGH.get(output) : "?") + "' input to take its place");
            }
            current = source.getAsJsonArray();
        }
        return current.deepCopy();
    }

    private static JsonObject inputs(JsonElement node) {
        return node != null && node.isJsonObject() && node.getAsJsonObject().has("inputs") && node.getAsJsonObject().get("inputs").isJsonObject()
                ? node.getAsJsonObject().getAsJsonObject("inputs") : null;
    }

    private static boolean isWholeLora(JsonElement value) {
        return value.isJsonPrimitive() && value.getAsJsonPrimitive().isString() && WHOLE_LORA.matcher(value.getAsString()).matches();
    }

    /** {@code ["node id", output index]} */
    private static boolean isLink(JsonElement value) {
        if (value == null || !value.isJsonArray() || value.getAsJsonArray().size() != 2) {
            return false;
        }
        JsonElement id = value.getAsJsonArray().get(0);
        JsonElement index = value.getAsJsonArray().get(1);
        return id.isJsonPrimitive() && index.isJsonPrimitive() && index.getAsJsonPrimitive().isNumber();
    }

    private static String linkNode(JsonElement link) {
        return link.getAsJsonArray().get(0).getAsString();
    }

    // --- the placeholders ---

    private static JsonElement walk(JsonElement element, String prompt, ImageRequest request, Map<String, Number> numbers, List<String> pictures) {
        if (element.isJsonObject()) {
            JsonObject result = new JsonObject();
            for (Map.Entry<String, JsonElement> entry : element.getAsJsonObject().entrySet()) {
                result.add(entry.getKey(), walk(entry.getValue(), prompt, request, numbers, pictures));
            }
            return result;
        }
        if (element.isJsonArray()) {
            JsonArray result = new JsonArray();
            for (JsonElement item : element.getAsJsonArray()) {
                result.add(walk(item, prompt, request, numbers, pictures));
            }
            return result;
        }
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
            String text = element.getAsString();
            Matcher whole = WHOLE_NUMBER.matcher(text);
            if (whole.matches()) {
                return new JsonPrimitive(numbers.get(whole.group(1)));
            }
            Matcher matcher = TEXT.matcher(text);
            return new JsonPrimitive(matcher.replaceAll(m -> Matcher.quoteReplacement(switch (m.group(1)) {
                case "prompt" -> prompt;
                case "negative" -> request.negative() == null ? "" : request.negative();
                case "lora" -> request.hasLora() ? request.lora().strip() : "";
                case "seed", "width", "height", "picture_width", "picture_height", "lora_strength" -> String.valueOf(numbers.get(m.group(1)));
                default -> {
                    int number = Integer.parseInt(m.group(1).substring("image".length()));
                    yield number <= pictures.size() ? pictures.get(number - 1) : "";
                }
            })));
        }
        return element;
    }
}
