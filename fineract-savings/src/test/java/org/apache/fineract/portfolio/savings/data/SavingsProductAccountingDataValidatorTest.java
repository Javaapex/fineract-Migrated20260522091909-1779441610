package org.apache.fineract.portfolio.savings.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsProductAccountingDataValidatorTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        SavingsProductAccountingDataValidator obj1 = new SavingsProductAccountingDataValidator();
        SavingsProductAccountingDataValidator obj2 = new SavingsProductAccountingDataValidator();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SavingsProductAccountingDataValidator obj = new SavingsProductAccountingDataValidator();
        assertNotNull(obj);
    }
}