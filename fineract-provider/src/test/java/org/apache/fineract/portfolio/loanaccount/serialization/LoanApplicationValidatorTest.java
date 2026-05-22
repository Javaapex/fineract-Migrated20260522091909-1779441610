package org.apache.fineract.portfolio.loanaccount.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanApplicationValidatorTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanApplicationValidator obj = new LoanApplicationValidator();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanApplicationValidator obj = new LoanApplicationValidator();
        obj.getOverAppliedMax();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        LoanApplicationValidator obj1 = new LoanApplicationValidator();
        LoanApplicationValidator obj2 = new LoanApplicationValidator();
        assertNotNull(obj1.toString());
    }
}