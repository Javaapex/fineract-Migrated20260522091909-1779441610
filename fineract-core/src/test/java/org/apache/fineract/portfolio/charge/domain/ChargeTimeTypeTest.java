package org.apache.fineract.portfolio.charge.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargeTimeTypeTest {

    @Test
    @DisplayName("Test ChargeTimeType enum values")
    void testValues() throws Exception {
        ChargeTimeType[] vals = ChargeTimeType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ChargeTimeType v : vals) {
            assertEquals(v, ChargeTimeType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (ChargeTimeType v : ChargeTimeType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (ChargeTimeType v : ChargeTimeType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test validLoanValues")
    void test_validLoanValues() throws Exception {
        for (ChargeTimeType v : ChargeTimeType.values()) {
            assertNotNull(v.validLoanValues());
        }
    }

    @Test
    @DisplayName("Test validWorkingCapitalLoan")
    void test_validWorkingCapitalLoan() throws Exception {
        for (ChargeTimeType v : ChargeTimeType.values()) {
            assertNotNull(v.validWorkingCapitalLoan());
        }
    }

    @Test
    @DisplayName("Test validWorkingCapitalLoanValues")
    void test_validWorkingCapitalLoanValues() throws Exception {
        for (ChargeTimeType v : ChargeTimeType.values()) {
            assertNotNull(v.validWorkingCapitalLoanValues());
        }
    }
}