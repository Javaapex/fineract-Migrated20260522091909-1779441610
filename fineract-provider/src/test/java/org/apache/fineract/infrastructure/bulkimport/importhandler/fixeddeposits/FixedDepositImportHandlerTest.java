package org.apache.fineract.infrastructure.bulkimport.importhandler.fixeddeposits;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FixedDepositImportHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FixedDepositImportHandler obj = new FixedDepositImportHandler(null);
        assertNotNull(obj);
    }
}