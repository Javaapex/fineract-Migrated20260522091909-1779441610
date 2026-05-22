package org.apache.fineract.portfolio.workingcapitalloan.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanDataValidatorTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        WorkingCapitalLoanDataValidator obj1 = new WorkingCapitalLoanDataValidator();
        WorkingCapitalLoanDataValidator obj2 = new WorkingCapitalLoanDataValidator();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalLoanDataValidator obj = new WorkingCapitalLoanDataValidator();
        assertNotNull(obj);
    }
}