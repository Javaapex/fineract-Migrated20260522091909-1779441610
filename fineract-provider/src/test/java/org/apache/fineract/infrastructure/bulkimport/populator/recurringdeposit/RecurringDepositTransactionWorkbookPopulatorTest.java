package org.apache.fineract.infrastructure.bulkimport.populator.recurringdeposit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RecurringDepositTransactionWorkbookPopulatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        RecurringDepositTransactionWorkbookPopulator obj = new RecurringDepositTransactionWorkbookPopulator(null, null, null, new java.util.ArrayList<>());
        assertNotNull(obj);
    }
}