package org.apache.fineract.mix.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MixTaxonomyMappingUpdateRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MixTaxonomyMappingUpdateRequest obj = new MixTaxonomyMappingUpdateRequest();
        assertNotNull(obj);
    }
}