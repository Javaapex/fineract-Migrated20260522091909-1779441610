package org.apache.fineract.portfolio.rate.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RateAppliesToTest {

    @Test
    @DisplayName("Test RateAppliesTo enum values")
    void testValues() throws Exception {
        RateAppliesTo[] vals = RateAppliesTo.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (RateAppliesTo v : vals) {
            assertEquals(v, RateAppliesTo.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (RateAppliesTo v : RateAppliesTo.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (RateAppliesTo v : RateAppliesTo.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (RateAppliesTo v : RateAppliesTo.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test isLoanRate")
    void test_isLoanRate() throws Exception {
        for (RateAppliesTo v : RateAppliesTo.values()) {
            assertNotNull(v.isLoanRate());
        }
    }

    @Test
    @DisplayName("Test validValues")
    void test_validValues() throws Exception {
        for (RateAppliesTo v : RateAppliesTo.values()) {
            assertNotNull(v.validValues());
        }
    }
}