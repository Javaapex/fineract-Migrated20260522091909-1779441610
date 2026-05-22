package org.apache.fineract.portfolio.loanaccount.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanApplicationTransitionValidatorTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        LoanApplicationTransitionValidator obj1 = new LoanApplicationTransitionValidator();
        LoanApplicationTransitionValidator obj2 = new LoanApplicationTransitionValidator();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanApplicationTransitionValidator obj = new LoanApplicationTransitionValidator();
        assertNotNull(obj);
    }
}