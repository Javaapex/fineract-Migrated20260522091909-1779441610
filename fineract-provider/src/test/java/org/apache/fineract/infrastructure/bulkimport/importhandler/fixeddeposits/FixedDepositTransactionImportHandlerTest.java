package org.apache.fineract.infrastructure.bulkimport.importhandler.fixeddeposits;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FixedDepositTransactionImportHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FixedDepositTransactionImportHandler obj = new FixedDepositTransactionImportHandler(null);
        assertNotNull(obj);
    }
}