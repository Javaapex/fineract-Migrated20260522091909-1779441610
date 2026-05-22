package org.apache.fineract.portfolio.calendar.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarTypeTest {

    @Test
    @DisplayName("Test CalendarType enum values")
    void testValues() throws Exception {
        CalendarType[] vals = CalendarType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (CalendarType v : vals) {
            assertEquals(v, CalendarType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (CalendarType v : CalendarType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (CalendarType v : CalendarType.values()) {
            assertNotNull(v.toString());
        }
    }

    @Test
    @DisplayName("Test isCollection")
    void test_isCollection() throws Exception {
        for (CalendarType v : CalendarType.values()) {
            assertNotNull(v.isCollection());
        }
    }
}