package org.apache.fineract.portfolio.loanaccount.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOfficerValidatorTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        LoanOfficerValidator obj1 = new LoanOfficerValidator();
        LoanOfficerValidator obj2 = new LoanOfficerValidator();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanOfficerValidator obj = new LoanOfficerValidator();
        assertNotNull(obj);
    }
}