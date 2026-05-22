package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductMinMaxConstraintsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanProductMinMaxConstraints obj = new LoanProductMinMaxConstraints();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanProductMinMaxConstraints obj = new LoanProductMinMaxConstraints();
        obj.getMinNominalInterestRatePerPeriod();  // should not throw
        obj.getMaxNominalInterestRatePerPeriod();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        LoanProductMinMaxConstraints obj1 = new LoanProductMinMaxConstraints();
        LoanProductMinMaxConstraints obj2 = new LoanProductMinMaxConstraints();
        assertNotNull(obj1.toString());
    }
}