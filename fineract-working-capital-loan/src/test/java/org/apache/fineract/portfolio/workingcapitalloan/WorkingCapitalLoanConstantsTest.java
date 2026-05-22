package org.apache.fineract.portfolio.workingcapitalloan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(WorkingCapitalLoanConstants.class);
        assertNotNull(WorkingCapitalLoanConstants.WCL_RESOURCE_NAME);
        assertNotNull(WorkingCapitalLoanConstants.localeParameterName);
        assertNotNull(WorkingCapitalLoanConstants.dateFormatParameterName);
        assertNotNull(WorkingCapitalLoanConstants.idParameterName);
        assertNotNull(WorkingCapitalLoanConstants.clientIdParameterName);
        assertNotNull(WorkingCapitalLoanConstants.productIdParameterName);
        assertNotNull(WorkingCapitalLoanConstants.fundIdParameterName);
        assertNotNull(WorkingCapitalLoanConstants.accountNoParameterName);
        assertNotNull(WorkingCapitalLoanConstants.externalIdParameterName);
        assertNotNull(WorkingCapitalLoanConstants.submittedOnDateParameterName);
        assertNotNull(WorkingCapitalLoanConstants.expectedDisbursementDateParameterName);
        assertNotNull(WorkingCapitalLoanConstants.submittedOnNoteParameterName);
        assertNotNull(WorkingCapitalLoanConstants.totalPaymentParamName);
        assertNotNull(WorkingCapitalLoanConstants.principalAmountParamName);
        assertNotNull(WorkingCapitalLoanConstants.APPROVE_LOAN_COMMAND);
        assertNotNull(WorkingCapitalLoanConstants.DISBURSE_LOAN_COMMAND);
        assertNotNull(WorkingCapitalLoanConstants.REPAYMENT_LOAN_COMMAND);
        assertNotNull(WorkingCapitalLoanConstants.GOODWILL_CREDIT_LOAN_COMMAND);
        assertNotNull(WorkingCapitalLoanConstants.CREDIT_BALANCE_REFUND_COMMAND);
        assertNotNull(WorkingCapitalLoanConstants.RESOURCE_NAME);
    }
}