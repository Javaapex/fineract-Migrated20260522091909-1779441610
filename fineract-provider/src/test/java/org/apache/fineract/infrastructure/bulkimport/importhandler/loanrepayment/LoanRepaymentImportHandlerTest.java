package org.apache.fineract.infrastructure.bulkimport.importhandler.loanrepayment;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanRepaymentImportHandlerTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(LoanRepaymentImportHandler.class);
        assertNotNull(LoanRepaymentImportHandler.SEPARATOR);
        assertNotNull(LoanRepaymentImportHandler.EMPTY_STR);
        assertNotNull(LoanRepaymentImportHandler.LOG);
    }
}