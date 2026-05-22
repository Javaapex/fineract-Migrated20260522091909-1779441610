package org.apache.fineract.portfolio.workingcapitalloanproduct;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanProductConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(WorkingCapitalLoanProductConstants.class);
        assertNotNull(WorkingCapitalLoanProductConstants.nameParamName);
        assertNotNull(WorkingCapitalLoanProductConstants.shortNameParamName);
        assertNotNull(WorkingCapitalLoanProductConstants.descriptionParamName);
        assertNotNull(WorkingCapitalLoanProductConstants.fundIdParamName);
        assertNotNull(WorkingCapitalLoanProductConstants.startDateParamName);
        assertNotNull(WorkingCapitalLoanProductConstants.closeDateParamName);
        assertNotNull(WorkingCapitalLoanProductConstants.externalIdParamName);
        assertNotNull(WorkingCapitalLoanProductConstants.currencyCodeParamName);
        assertNotNull(WorkingCapitalLoanProductConstants.digitsAfterDecimalParamName);
        assertNotNull(WorkingCapitalLoanProductConstants.inMultiplesOfParamName);
        assertNotNull(WorkingCapitalLoanProductConstants.amortizationTypeParamName);
        assertNotNull(WorkingCapitalLoanProductConstants.delinquencyBucketIdParamName);
        assertNotNull(WorkingCapitalLoanProductConstants.npvDayCountParamName);
        assertNotNull(WorkingCapitalLoanProductConstants.paymentAllocationParamName);
        assertNotNull(WorkingCapitalLoanProductConstants.minPrincipalParamName);
        assertNotNull(WorkingCapitalLoanProductConstants.principalParamName);
        assertNotNull(WorkingCapitalLoanProductConstants.maxPrincipalParamName);
        assertNotNull(WorkingCapitalLoanProductConstants.minPeriodPaymentRateParamName);
        assertNotNull(WorkingCapitalLoanProductConstants.periodPaymentRateParamName);
        assertNotNull(WorkingCapitalLoanProductConstants.maxPeriodPaymentRateParamName);
    }
}