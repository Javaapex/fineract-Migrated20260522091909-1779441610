package org.apache.fineract.portfolio.calendar.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarRemindByTest {

    @Test
    @DisplayName("Test CalendarRemindBy enum values")
    void testValues() throws Exception {
        CalendarRemindBy[] vals = CalendarRemindBy.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (CalendarRemindBy v : vals) {
            assertEquals(v, CalendarRemindBy.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (CalendarRemindBy v : CalendarRemindBy.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test toString")
    void test_toString() throws Exception {
        for (CalendarRemindBy v : CalendarRemindBy.values()) {
            assertNotNull(v.toString());
        }
    }
}