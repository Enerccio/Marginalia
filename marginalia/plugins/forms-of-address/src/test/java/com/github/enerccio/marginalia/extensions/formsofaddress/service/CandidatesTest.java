package com.github.enerccio.marginalia.extensions.formsofaddress.service;

import com.github.enerccio.marginalia.extensions.formsofaddress.model.AddressData;
import com.github.enerccio.marginalia.extensions.formsofaddress.service.AddressService.Candidate;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Which characters the import offers.
 */
class CandidatesTest {

    @Test
    void aNameIsOfferedOnceAndNotWhenItIsInTheMatrix() {
        AddressData data = new AddressData();
        data.add("Mara");
        List<Candidate> offered = AddressService.selectable(List.of(
                new Candidate("Rin", "a student", true), new Candidate("mara", "", true), new Candidate("Rin", "the entry", false),
                new Candidate("Harbour", "a place", false), new Candidate(" ", "", false), new Candidate(null, "", false)), data);
        assertEquals(List.of("Rin", "Harbour"), offered.stream().map(Candidate::name).toList());
        assertEquals(true, offered.getFirst().tracked());
    }
}
