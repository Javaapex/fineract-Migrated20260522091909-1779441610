package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRecalculationPeriodMethodTest {

    @Test
    @DisplayName("Test InterestRecalculationPeriodMethod enum values")
    void testValues() throws Exception {
        InterestRecalculationPeriodMethod[] vals = InterestRecalculationPeriodMethod.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (InterestRecalculationPeriodMethod v : vals) {
            assertEquals(v, InterestRecalculationPeriodMethod.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (InterestRecalculationPeriodMethod v : InterestRecalculationPeriodMethod.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (InterestRecalculationPeriodMethod v : InterestRecalculationPeriodMethod.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (InterestRecalculationPeriodMethod v : InterestRecalculationPeriodMethod.values()) {
            assertNotNull(v.getCode());
        }
    }
}