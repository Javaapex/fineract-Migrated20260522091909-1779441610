package org.apache.fineract.infrastructure.bulkimport.populator.charge;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargeWorkbookPopulatorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ChargeWorkbookPopulator obj = new ChargeWorkbookPopulator();
        assertNotNull(obj);
    }
}