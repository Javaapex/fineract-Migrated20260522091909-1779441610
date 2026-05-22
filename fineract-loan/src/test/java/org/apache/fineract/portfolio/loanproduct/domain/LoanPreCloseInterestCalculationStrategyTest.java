package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanPreCloseInterestCalculationStrategyTest {

    @Test
    @DisplayName("Test LoanPreCloseInterestCalculationStrategy enum values")
    void testValues() throws Exception {
        LoanPreCloseInterestCalculationStrategy[] vals = LoanPreCloseInterestCalculationStrategy.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanPreCloseInterestCalculationStrategy v : vals) {
            assertEquals(v, LoanPreCloseInterestCalculationStrategy.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (LoanPreCloseInterestCalculationStrategy v : LoanPreCloseInterestCalculationStrategy.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (LoanPreCloseInterestCalculationStrategy v : LoanPreCloseInterestCalculationStrategy.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (LoanPreCloseInterestCalculationStrategy v : LoanPreCloseInterestCalculationStrategy.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test getMinValue")
    void test_getMinValue() throws Exception {
        for (LoanPreCloseInterestCalculationStrategy v : LoanPreCloseInterestCalculationStrategy.values()) {
            assertNotNull(v.getMinValue());
        }
    }

    @Test
    @DisplayName("Test getMaxValue")
    void test_getMaxValue() throws Exception {
        for (LoanPreCloseInterestCalculationStrategy v : LoanPreCloseInterestCalculationStrategy.values()) {
            assertNotNull(v.getMaxValue());
        }
    }
}