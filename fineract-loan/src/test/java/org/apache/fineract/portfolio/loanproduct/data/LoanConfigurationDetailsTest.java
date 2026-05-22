package org.apache.fineract.portfolio.loanproduct.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanConfigurationDetailsTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanConfigurationDetails obj = new LoanConfigurationDetails(null, java.math.BigDecimal.ONE, java.math.BigDecimal.ONE, 1, 1, 1, 1, null, null, null, null, null, null, 1, 1, true, null, true, true, null, null, true, null);
        assertNotNull(obj);
        obj.isAllowPartialPeriodInterestCalculation();
        obj.getCurrencyData();
        obj.getGraceOnInterestCharged();
        obj.getGraceOnInterestPayment();
        obj.getGraceOnPrincipalPayment();
        obj.getRecurringMoratoriumOnPrincipalPeriods();
        obj.getNominalInterestRatePerPeriod();
        obj.getInterestPeriodFrequencyType();
        obj.getAnnualNominalInterestRate();
        obj.getInterestMethod();
    }
}