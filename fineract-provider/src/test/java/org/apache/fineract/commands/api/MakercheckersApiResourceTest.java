package org.apache.fineract.commands.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MakercheckersApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MakercheckersApiResource obj = new MakercheckersApiResource();
        assertNotNull(obj);
    }
}