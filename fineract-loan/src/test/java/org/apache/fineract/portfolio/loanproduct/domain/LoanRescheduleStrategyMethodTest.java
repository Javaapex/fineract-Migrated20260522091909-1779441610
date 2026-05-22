package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanRescheduleStrategyMethodTest {

    @Test
    @DisplayName("Test LoanRescheduleStrategyMethod enum values")
    void testValues() throws Exception {
        LoanRescheduleStrategyMethod[] vals = LoanRescheduleStrategyMethod.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanRescheduleStrategyMethod v : vals) {
            assertEquals(v, LoanRescheduleStrategyMethod.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (LoanRescheduleStrategyMethod v : LoanRescheduleStrategyMethod.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (LoanRescheduleStrategyMethod v : LoanRescheduleStrategyMethod.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (LoanRescheduleStrategyMethod v : LoanRescheduleStrategyMethod.values()) {
            assertNotNull(v.getCode());
        }
    }
}