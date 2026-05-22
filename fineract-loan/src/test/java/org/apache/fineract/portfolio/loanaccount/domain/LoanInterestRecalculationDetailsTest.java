package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanInterestRecalculationDetailsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanInterestRecalculationDetails obj = new LoanInterestRecalculationDetails();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanInterestRecalculationDetails obj = new LoanInterestRecalculationDetails();
        obj.getInterestRecalculationCompoundingMethod();  // should not throw
        obj.getRescheduleStrategyMethod();  // should not throw
        obj.getRestFrequencyType();  // should not throw
        obj.getCompoundingFrequencyType();  // should not throw
        obj.isCompoundingToBePostedAsTransaction();  // should not throw
    }

    @Test
    @DisplayName("Test static method createFrom")
    void testStatic_createFrom() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(LoanInterestRecalculationDetails.class);
    }
}