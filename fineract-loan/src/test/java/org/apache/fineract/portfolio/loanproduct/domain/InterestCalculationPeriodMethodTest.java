package org.apache.fineract.portfolio.loanproduct.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InterestCalculationPeriodMethodTest {

    @Test
    @DisplayName("Test InterestCalculationPeriodMethod enum values")
    void testValues() throws Exception {
        InterestCalculationPeriodMethod[] vals = InterestCalculationPeriodMethod.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (InterestCalculationPeriodMethod v : vals) {
            assertEquals(v, InterestCalculationPeriodMethod.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (InterestCalculationPeriodMethod v : InterestCalculationPeriodMethod.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (InterestCalculationPeriodMethod v : InterestCalculationPeriodMethod.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (InterestCalculationPeriodMethod v : InterestCalculationPeriodMethod.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test isDaily")
    void test_isDaily() throws Exception {
        for (InterestCalculationPeriodMethod v : InterestCalculationPeriodMethod.values()) {
            assertNotNull(v.isDaily());
        }
    }

    @Test
    @DisplayName("Test isSameAsRepaymentPeriod")
    void test_isSameAsRepaymentPeriod() throws Exception {
        for (InterestCalculationPeriodMethod v : InterestCalculationPeriodMethod.values()) {
            assertNotNull(v.isSameAsRepaymentPeriod());
        }
    }
}