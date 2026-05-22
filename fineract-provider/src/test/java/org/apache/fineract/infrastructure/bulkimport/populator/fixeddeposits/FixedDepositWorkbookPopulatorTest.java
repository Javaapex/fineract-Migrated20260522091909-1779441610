package org.apache.fineract.infrastructure.bulkimport.populator.fixeddeposits;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FixedDepositWorkbookPopulatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FixedDepositWorkbookPopulator obj = new FixedDepositWorkbookPopulator(null, null, null, null);
        assertNotNull(obj);
    }
}