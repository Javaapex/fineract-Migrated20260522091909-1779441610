package org.apache.fineract.portfolio.calendar.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarFrequencyTypeTest {

    @Test
    @DisplayName("Test CalendarFrequencyType enum values")
    void testValues() throws Exception {
        CalendarFrequencyType[] vals = CalendarFrequencyType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (CalendarFrequencyType v : vals) {
            assertEquals(v, CalendarFrequencyType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (CalendarFrequencyType v : CalendarFrequencyType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test fromString")
    void test_fromString() throws Exception {
        for (CalendarFrequencyType v : CalendarFrequencyType.values()) {
            assertNotNull(v.fromString());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (CalendarFrequencyType v : CalendarFrequencyType.values()) {
            assertNotNull(v.toString());
        }
    }

    @Test
    @DisplayName("Test isWeekly")
    void test_isWeekly() throws Exception {
        for (CalendarFrequencyType v : CalendarFrequencyType.values()) {
            assertNotNull(v.isWeekly());
        }
    }

    @Test
    @DisplayName("Test isMonthly")
    void test_isMonthly() throws Exception {
        for (CalendarFrequencyType v : CalendarFrequencyType.values()) {
            assertNotNull(v.isMonthly());
        }
    }
}