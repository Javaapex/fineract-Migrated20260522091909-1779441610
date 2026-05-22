package org.apache.fineract.portfolio.common.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PeriodFrequencyTypeTest {

    @Test
    @DisplayName("Test PeriodFrequencyType enum values")
    void testValues() throws Exception {
        PeriodFrequencyType[] vals = PeriodFrequencyType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (PeriodFrequencyType v : vals) {
            assertEquals(v, PeriodFrequencyType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (PeriodFrequencyType v : PeriodFrequencyType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (PeriodFrequencyType v : PeriodFrequencyType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (PeriodFrequencyType v : PeriodFrequencyType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test isMonthly")
    void test_isMonthly() throws Exception {
        for (PeriodFrequencyType v : PeriodFrequencyType.values()) {
            assertNotNull(v.isMonthly());
        }
    }

    @Test
    @DisplayName("Test isYearly")
    void test_isYearly() throws Exception {
        for (PeriodFrequencyType v : PeriodFrequencyType.values()) {
            assertNotNull(v.isYearly());
        }
    }
}