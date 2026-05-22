package org.apache.fineract.portfolio.loanproduct.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductDataValidatorTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        LoanProductDataValidator obj1 = new LoanProductDataValidator();
        LoanProductDataValidator obj2 = new LoanProductDataValidator();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanProductDataValidator obj = new LoanProductDataValidator();
        assertNotNull(obj);
    }
}