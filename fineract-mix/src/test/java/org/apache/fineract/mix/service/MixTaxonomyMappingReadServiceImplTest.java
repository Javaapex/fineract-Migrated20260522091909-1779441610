package org.apache.fineract.mix.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MixTaxonomyMappingReadServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MixTaxonomyMappingReadServiceImpl obj = new MixTaxonomyMappingReadServiceImpl();
        assertNotNull(obj);
    }
}