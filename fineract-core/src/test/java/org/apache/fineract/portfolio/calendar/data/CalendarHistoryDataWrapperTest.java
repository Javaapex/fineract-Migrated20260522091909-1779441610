package org.apache.fineract.portfolio.calendar.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarHistoryDataWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CalendarHistoryDataWrapper obj = new CalendarHistoryDataWrapper(null);
        assertNotNull(obj);
        obj.getCalendarHistory();
        obj.getCalendarHistoryList();
    }
}