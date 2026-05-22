package org.apache.fineract.portfolio.calendar.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarEntityTypeTest {

    @Test
    @DisplayName("Test CalendarEntityType enum values")
    void testValues() throws Exception {
        CalendarEntityType[] vals = CalendarEntityType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (CalendarEntityType v : vals) {
            assertEquals(v, CalendarEntityType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (CalendarEntityType v : CalendarEntityType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (CalendarEntityType v : CalendarEntityType.values()) {
            assertNotNull(v.toString());
        }
    }

    @Test
    @DisplayName("Test isGroup")
    void test_isGroup() throws Exception {
        for (CalendarEntityType v : CalendarEntityType.values()) {
            assertNotNull(v.isGroup());
        }
    }

    @Test
    @DisplayName("Test isGroup")
    void test_isGroup() throws Exception {
        for (CalendarEntityType v : CalendarEntityType.values()) {
            assertNotNull(v.isGroup());
        }
    }

    @Test
    @DisplayName("Test isCenter")
    void test_isCenter() throws Exception {
        for (CalendarEntityType v : CalendarEntityType.values()) {
            assertNotNull(v.isCenter());
        }
    }
}