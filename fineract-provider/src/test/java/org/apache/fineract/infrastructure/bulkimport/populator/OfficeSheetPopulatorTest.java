package org.apache.fineract.infrastructure.bulkimport.populator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OfficeSheetPopulatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        OfficeSheetPopulator obj = new OfficeSheetPopulator(null);
        assertNotNull(obj);
        obj.getOffices();
        obj.getOfficeNames();
    }
}