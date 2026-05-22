package org.apache.fineract.portfolio.common.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DaysInMonthTypeTest {

    @Test
    @DisplayName("Test DaysInMonthType enum values")
    void testValues() throws Exception {
        DaysInMonthType[] vals = DaysInMonthType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (DaysInMonthType v : vals) {
            assertEquals(v, DaysInMonthType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (DaysInMonthType v : DaysInMonthType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (DaysInMonthType v : DaysInMonthType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test integerValues")
    void test_integerValues() throws Exception {
        for (DaysInMonthType v : DaysInMonthType.values()) {
            assertNotNull(v.integerValues());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (DaysInMonthType v : DaysInMonthType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test isDaysInMonth_30")
    void test_isDaysInMonth_30() throws Exception {
        for (DaysInMonthType v : DaysInMonthType.values()) {
            assertNotNull(v.isDaysInMonth_30());
        }
    }
}