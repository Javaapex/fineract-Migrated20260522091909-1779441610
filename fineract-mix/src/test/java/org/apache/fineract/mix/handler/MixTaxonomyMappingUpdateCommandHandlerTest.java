package org.apache.fineract.mix.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MixTaxonomyMappingUpdateCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MixTaxonomyMappingUpdateCommandHandler obj = new MixTaxonomyMappingUpdateCommandHandler();
        assertNotNull(obj);
    }
}