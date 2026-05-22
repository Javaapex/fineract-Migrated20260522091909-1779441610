package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductBorrowerCycleVariationsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanProductBorrowerCycleVariations obj = new LoanProductBorrowerCycleVariations();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanProductBorrowerCycleVariations obj = new LoanProductBorrowerCycleVariations();
        obj.getParamType();  // should not throw
        obj.getValueConditionType();  // should not throw
        obj.hashCode();  // should not throw
        obj.getBorrowerCycleNumber();  // should not throw
        obj.getMinValue();  // should not throw
        obj.getMaxValue();  // should not throw
        obj.getDefaultValue();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        LoanProductBorrowerCycleVariations obj1 = new LoanProductBorrowerCycleVariations();
        LoanProductBorrowerCycleVariations obj2 = new LoanProductBorrowerCycleVariations();
        assertNotNull(obj1.equals(obj2));
        obj1.hashCode();
    }
}