package org.apache.fineract.infrastructure.bulkimport.importhandler.recurringdeposit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RecurringDepositImportHandlerTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(RecurringDepositImportHandler.class);
        assertNotNull(RecurringDepositImportHandler.WEEKS);
        assertNotNull(RecurringDepositImportHandler.DAYS);
        assertNotNull(RecurringDepositImportHandler.MONTHS);
        assertNotNull(RecurringDepositImportHandler.YEARS);
        assertNotNull(RecurringDepositImportHandler.LOG);
    }
}