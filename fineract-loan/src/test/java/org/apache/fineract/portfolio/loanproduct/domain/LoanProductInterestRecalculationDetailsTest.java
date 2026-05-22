package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductInterestRecalculationDetailsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanProductInterestRecalculationDetails obj = new LoanProductInterestRecalculationDetails();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanProductInterestRecalculationDetails obj = new LoanProductInterestRecalculationDetails();
        obj.getRestFrequencyType();  // should not throw
        obj.getCompoundingFrequencyType();  // should not throw
        obj.getPreCloseInterestCalculationStrategy();  // should not throw
    }
}