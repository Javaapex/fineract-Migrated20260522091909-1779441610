package org.apache.fineract.infrastructure.bulkimport.populator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargeSheetPopulatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ChargeSheetPopulator obj = new ChargeSheetPopulator(null);
        assertNotNull(obj);
        obj.getChargesSize();
        obj.getCharges();
    }
}