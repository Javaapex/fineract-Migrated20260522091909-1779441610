package org.apache.fineract.infrastructure.bulkimport.populator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GlAccountSheetPopulatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        GlAccountSheetPopulator obj = new GlAccountSheetPopulator(new java.util.ArrayList<>());
        assertNotNull(obj);
        obj.getGlAccountNamesSize();
    }
}