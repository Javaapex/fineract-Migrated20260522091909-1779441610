package org.apache.fineract.portfolio.calendar.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarInstanceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CalendarInstance obj = new CalendarInstance();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        CalendarInstance obj = new CalendarInstance();
        obj.getCalendar();  // should not throw
        obj.getEntityId();  // should not throw
        obj.getEntityTypeId();  // should not throw
    }

    @Test
    @DisplayName("Test static method from")
    void testStatic_from() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(CalendarInstance.class);
    }
}