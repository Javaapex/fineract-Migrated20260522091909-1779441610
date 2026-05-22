package org.apache.fineract.infrastructure.bulkimport.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(LoanConstants.class);
        assertNotNull(LoanConstants.OFFICE_NAME_COL);
        assertNotNull(LoanConstants.LOAN_TYPE_COL);
        assertNotNull(LoanConstants.CLIENT_NAME_COL);
        assertNotNull(LoanConstants.CLIENT_EXTERNAL_ID);
        assertNotNull(LoanConstants.PRODUCT_COL);
        assertNotNull(LoanConstants.LOAN_OFFICER_NAME_COL);
        assertNotNull(LoanConstants.SUBMITTED_ON_DATE_COL);
        assertNotNull(LoanConstants.APPROVED_DATE_COL);
        assertNotNull(LoanConstants.DISBURSED_DATE_COL);
        assertNotNull(LoanConstants.DISBURSED_PAYMENT_TYPE_COL);
        assertNotNull(LoanConstants.FUND_NAME_COL);
        assertNotNull(LoanConstants.PRINCIPAL_COL);
        assertNotNull(LoanConstants.NO_OF_REPAYMENTS_COL);
        assertNotNull(LoanConstants.REPAID_EVERY_COL);
        assertNotNull(LoanConstants.REPAID_EVERY_FREQUENCY_COL);
        assertNotNull(LoanConstants.LOAN_TERM_COL);
        assertNotNull(LoanConstants.LOAN_TERM_FREQUENCY_COL);
        assertNotNull(LoanConstants.NOMINAL_INTEREST_RATE_COL);
        assertNotNull(LoanConstants.NOMINAL_INTEREST_RATE_FREQUENCY_COL);
        assertNotNull(LoanConstants.AMORTIZATION_COL);
    }
}