package org.apache.fineract.infrastructure.bulkimport.importhandler.recurringdeposit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RecurringDepositTransactionImportHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        RecurringDepositTransactionImportHandler obj = new RecurringDepositTransactionImportHandler(null);
        assertNotNull(obj);
    }
}