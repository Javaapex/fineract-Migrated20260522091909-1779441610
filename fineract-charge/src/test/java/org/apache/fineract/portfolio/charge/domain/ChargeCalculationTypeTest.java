package org.apache.fineract.portfolio.charge.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargeCalculationTypeTest {

    @Test
    @DisplayName("Test ChargeCalculationType enum values")
    void testValues() throws Exception {
        ChargeCalculationType[] vals = ChargeCalculationType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ChargeCalculationType v : vals) {
            assertEquals(v, ChargeCalculationType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test validEnumsForWorkingCapitalLoan")
    void test_validEnumsForWorkingCapitalLoan() throws Exception {
        for (ChargeCalculationType v : ChargeCalculationType.values()) {
            assertNotNull(v.validEnumsForWorkingCapitalLoan());
        }
    }

    @Test
    @DisplayName("Test validEnumsForWorkingCapitalLoanSpecifiedDueDate")
    void test_validEnumsForWorkingCapitalLoanSpecifiedDueDate() throws Exception {
        for (ChargeCalculationType v : ChargeCalculationType.values()) {
            assertNotNull(v.validEnumsForWorkingCapitalLoanSpecifiedDueDate());
        }
    }

    @Test
    @DisplayName("Test validValuesForWorkingCapitalLoanSpecifiedDueDate")
    void test_validValuesForWorkingCapitalLoanSpecifiedDueDate() throws Exception {
        for (ChargeCalculationType v : ChargeCalculationType.values()) {
            assertNotNull(v.validValuesForWorkingCapitalLoanSpecifiedDueDate());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (ChargeCalculationType v : ChargeCalculationType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (ChargeCalculationType v : ChargeCalculationType.values()) {
            assertNotNull(v.getCode());
        }
    }
}