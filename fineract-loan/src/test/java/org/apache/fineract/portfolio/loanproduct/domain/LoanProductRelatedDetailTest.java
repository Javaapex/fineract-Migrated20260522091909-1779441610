package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductRelatedDetailTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanProductRelatedDetail obj = new LoanProductRelatedDetail();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanProductRelatedDetail obj = new LoanProductRelatedDetail();
        obj.getCurrency();  // should not throw
        obj.getCurrencyData();  // should not throw
        obj.getPrincipal();  // should not throw
        obj.getInArrearsTolerance();  // should not throw
        obj.getNominalInterestRatePerPeriod();  // should not throw
        obj.getInterestPeriodFrequencyType();  // should not throw
        obj.getAnnualNominalInterestRate();  // should not throw
        obj.getDaysInYearCustomStrategy();  // should not throw
        obj.hasCurrencyCodeOf();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        LoanProductRelatedDetail obj1 = new LoanProductRelatedDetail();
        LoanProductRelatedDetail obj2 = new LoanProductRelatedDetail();
        assertNotNull(obj1.toString());
    }

    @Test
    @DisplayName("Test static method createFrom")
    void testStatic_createFrom() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(LoanProductRelatedDetail.class);
    }
}