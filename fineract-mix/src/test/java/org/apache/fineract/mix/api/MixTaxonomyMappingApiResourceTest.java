package org.apache.fineract.mix.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MixTaxonomyMappingApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MixTaxonomyMappingApiResource obj = new MixTaxonomyMappingApiResource();
        assertNotNull(obj);
    }
}