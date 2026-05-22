package org.apache.fineract.portfolio.common.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NthDayTypeTest {

    @Test
    @DisplayName("Test NthDayType enum values")
    void testValues() throws Exception {
        NthDayType[] vals = NthDayType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (NthDayType v : vals) {
            assertEquals(v, NthDayType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (NthDayType v : NthDayType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (NthDayType v : NthDayType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (NthDayType v : NthDayType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test isLastDay")
    void test_isLastDay() throws Exception {
        for (NthDayType v : NthDayType.values()) {
            assertNotNull(v.isLastDay());
        }
    }

    @Test
    @DisplayName("Test isOnDay")
    void test_isOnDay() throws Exception {
        for (NthDayType v : NthDayType.values()) {
            assertNotNull(v.isOnDay());
        }
    }
}