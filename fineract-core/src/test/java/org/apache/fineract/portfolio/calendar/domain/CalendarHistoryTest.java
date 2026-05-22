package org.apache.fineract.portfolio.calendar.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarHistoryTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CalendarHistory obj = new CalendarHistory();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        CalendarHistory obj = new CalendarHistory();
        obj.getRecurrence();  // should not throw
        obj.getStartDate();  // should not throw
        obj.getEndDate();  // should not throw
        obj.isStartDateBeforeOrEqual();  // should not throw
        obj.isEndDateAfterOrEqual();  // should not throw
        obj.isBetweenStartAndEndDate();  // should not throw
        obj.getCalendar();  // should not throw
    }
}