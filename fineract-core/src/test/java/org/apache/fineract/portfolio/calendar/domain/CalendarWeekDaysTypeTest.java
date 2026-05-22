package org.apache.fineract.portfolio.calendar.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarWeekDaysTypeTest {

    @Test
    @DisplayName("Test CalendarWeekDaysType enum values")
    void testValues() throws Exception {
        CalendarWeekDaysType[] vals = CalendarWeekDaysType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (CalendarWeekDaysType v : vals) {
            assertEquals(v, CalendarWeekDaysType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (CalendarWeekDaysType v : CalendarWeekDaysType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (CalendarWeekDaysType v : CalendarWeekDaysType.values()) {
            assertNotNull(v.toString());
        }
    }

    @Test
    @DisplayName("Test fromString")
    void test_fromString() throws Exception {
        for (CalendarWeekDaysType v : CalendarWeekDaysType.values()) {
            assertNotNull(v.fromString());
        }
    }
}