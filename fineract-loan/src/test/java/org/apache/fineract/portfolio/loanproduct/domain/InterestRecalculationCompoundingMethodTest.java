package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestRecalculationCompoundingMethodTest {

    @Test
    @DisplayName("Test InterestRecalculationCompoundingMethod enum values")
    void testValues() throws Exception {
        InterestRecalculationCompoundingMethod[] vals = InterestRecalculationCompoundingMethod.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (InterestRecalculationCompoundingMethod v : vals) {
            assertEquals(v, InterestRecalculationCompoundingMethod.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (InterestRecalculationCompoundingMethod v : InterestRecalculationCompoundingMethod.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (InterestRecalculationCompoundingMethod v : InterestRecalculationCompoundingMethod.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (InterestRecalculationCompoundingMethod v : InterestRecalculationCompoundingMethod.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test isFeeCompoundingEnabled")
    void test_isFeeCompoundingEnabled() throws Exception {
        for (InterestRecalculationCompoundingMethod v : InterestRecalculationCompoundingMethod.values()) {
            assertNotNull(v.isFeeCompoundingEnabled());
        }
    }

    @Test
    @DisplayName("Test isCompoundingEnabled")
    void test_isCompoundingEnabled() throws Exception {
        for (InterestRecalculationCompoundingMethod v : InterestRecalculationCompoundingMethod.values()) {
            assertNotNull(v.isCompoundingEnabled());
        }
    }
}