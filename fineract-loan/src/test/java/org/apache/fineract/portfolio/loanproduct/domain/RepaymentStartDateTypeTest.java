package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RepaymentStartDateTypeTest {

    @Test
    @DisplayName("Test RepaymentStartDateType enum values")
    void testValues() throws Exception {
        RepaymentStartDateType[] vals = RepaymentStartDateType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (RepaymentStartDateType v : vals) {
            assertEquals(v, RepaymentStartDateType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (RepaymentStartDateType v : RepaymentStartDateType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (RepaymentStartDateType v : RepaymentStartDateType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (RepaymentStartDateType v : RepaymentStartDateType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test isDisbursementDate")
    void test_isDisbursementDate() throws Exception {
        for (RepaymentStartDateType v : RepaymentStartDateType.values()) {
            assertNotNull(v.isDisbursementDate());
        }
    }

    @Test
    @DisplayName("Test isSubmittedOnDate")
    void test_isSubmittedOnDate() throws Exception {
        for (RepaymentStartDateType v : RepaymentStartDateType.values()) {
            assertNotNull(v.isSubmittedOnDate());
        }
    }
}