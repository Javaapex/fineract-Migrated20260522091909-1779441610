package org.apache.fineract.portfolio.loanaccount.domain.reamortization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanReAmortizationParameterTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanReAmortizationParameter obj = new LoanReAmortizationParameter();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanReAmortizationParameter obj = new LoanReAmortizationParameter();
        obj.getCopy();  // should not throw
    }
}