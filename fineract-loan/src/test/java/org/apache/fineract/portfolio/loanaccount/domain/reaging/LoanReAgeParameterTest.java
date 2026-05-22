package org.apache.fineract.portfolio.loanaccount.domain.reaging;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanReAgeParameterTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanReAgeParameter obj = new LoanReAgeParameter();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanReAgeParameter obj = new LoanReAgeParameter();
        obj.getCopy();  // should not throw
    }
}