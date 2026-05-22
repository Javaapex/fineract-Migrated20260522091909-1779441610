package org.apache.fineract.mix.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MixTaxonomyReadServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MixTaxonomyReadServiceImpl obj = new MixTaxonomyReadServiceImpl();
        assertNotNull(obj);
    }
}