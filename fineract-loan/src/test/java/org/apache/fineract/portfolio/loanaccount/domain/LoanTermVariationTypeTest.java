package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTermVariationTypeTest {

    @Test
    @DisplayName("Test LoanTermVariationType enum values")
    void testValues() throws Exception {
        LoanTermVariationType[] vals = LoanTermVariationType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (LoanTermVariationType v : vals) {
            assertEquals(v, LoanTermVariationType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (LoanTermVariationType v : LoanTermVariationType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (LoanTermVariationType v : LoanTermVariationType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (LoanTermVariationType v : LoanTermVariationType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test isEMIAmountVariation")
    void test_isEMIAmountVariation() throws Exception {
        for (LoanTermVariationType v : LoanTermVariationType.values()) {
            assertNotNull(v.isEMIAmountVariation());
        }
    }

    @Test
    @DisplayName("Test isInterestRateVariation")
    void test_isInterestRateVariation() throws Exception {
        for (LoanTermVariationType v : LoanTermVariationType.values()) {
            assertNotNull(v.isInterestRateVariation());
        }
    }
}