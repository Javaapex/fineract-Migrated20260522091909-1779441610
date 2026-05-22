package org.apache.fineract.portfolio.calendar.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarDateExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CalendarDateException obj = new CalendarDateException(null, null, null);
        assertNotNull(obj);
    }
}