package org.apache.fineract.infrastructure.bulkimport.populator.fixeddeposits;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FixedDepositTransactionWorkbookPopulatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FixedDepositTransactionWorkbookPopulator obj = new FixedDepositTransactionWorkbookPopulator(null, null, null, new java.util.ArrayList<>());
        assertNotNull(obj);
    }
}