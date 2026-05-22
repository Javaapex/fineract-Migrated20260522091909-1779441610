package org.apache.fineract.infrastructure.bulkimport.populator.recurringdeposit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RecurringDepositWorkbookPopulatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        RecurringDepositWorkbookPopulator obj = new RecurringDepositWorkbookPopulator(null, null, null, null);
        assertNotNull(obj);
    }
}