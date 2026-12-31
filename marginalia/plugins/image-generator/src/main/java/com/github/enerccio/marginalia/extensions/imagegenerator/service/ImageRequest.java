package com.github.enerccio.marginalia.extensions.imagegenerator.service;

import java.util.List;

/**
 * One image to make.
 *
 * @param prompt       what the picture shows
 * @param negative     what it must not show, may be empty
 * @param seed         the seed; a new one for every reroll
 * @param lora         ComfyUI: the file of the LoRA for {@code {{lora}}}; null or blank for none (the LoRA nodes are bypassed)
 * @param loraStrength ComfyUI: the number for {@code {{lora_strength}}}
 * @param references   ComfyUI: the pictures for {@code {{image1}}}, {@code {{image2}}}...; never null
 * @param mask         ComfyUI: draws only a part of the first reference picture again: a picture of its size, white there and black elsewhere; null for
 *                     a new picture
 */
public record ImageRequest(String prompt, String negative, long seed, int width, int height, String lora, double loraStrength,
                           List<byte[]> references, byte[] mask) {

    public ImageRequest(String prompt, String negative, long seed, int width, int height, String lora, double loraStrength, List<byte[]> references) {
        this(prompt, negative, seed, width, height, lora, loraStrength, references, null);
    }

    public ImageRequest(String prompt, String negative, long seed, int width, int height, String lora, double loraStrength) {
        this(prompt, negative, seed, width, height, lora, loraStrength, List.of());
    }

    public ImageRequest(String prompt, String negative, long seed, int width, int height) {
        this(prompt, negative, seed, width, height, null, 1.0);
    }

    /** Whether a LoRA was chosen. */
    public boolean hasLora() {
        return lora != null && !lora.isBlank();
    }
}
