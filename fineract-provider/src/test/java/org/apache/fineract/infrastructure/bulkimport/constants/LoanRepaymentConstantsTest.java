package org.apache.fineract.infrastructure.bulkimport.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanRepaymentConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(LoanRepaymentConstants.class);
        assertNotNull(LoanRepaymentConstants.OFFICE_NAME_COL);
        assertNotNull(LoanRepaymentConstants.CLIENT_NAME_COL);
        assertNotNull(LoanRepaymentConstants.CLIENT_EXTERNAL_ID);
        assertNotNull(LoanRepaymentConstants.LOAN_ACCOUNT_NO_COL);
        assertNotNull(LoanRepaymentConstants.PRODUCT_COL);
        assertNotNull(LoanRepaymentConstants.PRINCIPAL_COL);
        assertNotNull(LoanRepaymentConstants.TOTAL_OUTSTANDING_AMOUNT_COL);
        assertNotNull(LoanRepaymentConstants.LOAN_DISBURSEMENT_DATE_COL);
        assertNotNull(LoanRepaymentConstants.AMOUNT_COL);
        assertNotNull(LoanRepaymentConstants.REPAID_ON_DATE_COL);
        assertNotNull(LoanRepaymentConstants.REPAYMENT_TYPE_COL);
        assertNotNull(LoanRepaymentConstants.ACCOUNT_NO_COL);
        assertNotNull(LoanRepaymentConstants.CHECK_NO_COL);
        assertNotNull(LoanRepaymentConstants.ROUTING_CODE_COL);
        assertNotNull(LoanRepaymentConstants.RECEIPT_NO_COL);
        assertNotNull(LoanRepaymentConstants.BANK_NO_COL);
        assertNotNull(LoanRepaymentConstants.STATUS_COL);
        assertNotNull(LoanRepaymentConstants.LOOKUP_CLIENT_NAME_COL);
        assertNotNull(LoanRepaymentConstants.LOOKUP_CLIENT_EXTERNAL_ID);
        assertNotNull(LoanRepaymentConstants.LOOKUP_ACCOUNT_NO_COL);
    }
}