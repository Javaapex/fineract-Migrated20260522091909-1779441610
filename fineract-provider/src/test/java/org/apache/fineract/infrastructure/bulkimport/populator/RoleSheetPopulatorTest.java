package org.apache.fineract.infrastructure.bulkimport.populator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RoleSheetPopulatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        RoleSheetPopulator obj = new RoleSheetPopulator(new java.util.ArrayList<>());
        assertNotNull(obj);
    }
}