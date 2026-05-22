package org.apache.fineract.portfolio.calendar.data.request;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CalendarRequest obj = new CalendarRequest();
        assertNotNull(obj);
    }
}