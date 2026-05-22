package org.apache.fineract.portfolio.calendar.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CalendarData obj = new CalendarData("test", "test", null, true, null, 1, null, "test", "test", "test");
        assertNotNull(obj);
        obj.isStartDateBeforeOrEqual();
        obj.isEndDateAfterOrEqual();
        obj.isBetweenStartAndEndDate();
        obj.isValidRecurringDate();
    }
}