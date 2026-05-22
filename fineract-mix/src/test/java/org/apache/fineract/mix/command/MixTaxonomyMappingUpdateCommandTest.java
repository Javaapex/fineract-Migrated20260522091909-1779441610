package org.apache.fineract.mix.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MixTaxonomyMappingUpdateCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MixTaxonomyMappingUpdateCommand obj = new MixTaxonomyMappingUpdateCommand();
        assertNotNull(obj);
    }
}