package org.apache.fineract.infrastructure.bulkimport.importhandler.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsTransactionImportHandlerTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(SavingsTransactionImportHandler.class);
        assertNotNull(SavingsTransactionImportHandler.TRANSACTION_TYPE);
        assertNotNull(SavingsTransactionImportHandler.REVERSED);
        assertNotNull(SavingsTransactionImportHandler.INTERESTED_POSTED_AS_ON);
        assertNotNull(SavingsTransactionImportHandler.WITHDRAWAL);
        assertNotNull(SavingsTransactionImportHandler.DEPOSIT);
        assertNotNull(SavingsTransactionImportHandler.LOG);
    }
}