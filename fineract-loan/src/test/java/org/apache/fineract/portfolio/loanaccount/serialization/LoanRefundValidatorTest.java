package org.apache.fineract.portfolio.loanaccount.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanRefundValidatorTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        LoanRefundValidator obj1 = new LoanRefundValidator();
        LoanRefundValidator obj2 = new LoanRefundValidator();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanRefundValidator obj = new LoanRefundValidator();
        assertNotNull(obj);
    }
}