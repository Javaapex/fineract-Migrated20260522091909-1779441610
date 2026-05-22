package org.apache.fineract.mix.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MixTaxonomyMappingWriteServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MixTaxonomyMappingWriteServiceImpl obj = new MixTaxonomyMappingWriteServiceImpl();
        assertNotNull(obj);
    }
}