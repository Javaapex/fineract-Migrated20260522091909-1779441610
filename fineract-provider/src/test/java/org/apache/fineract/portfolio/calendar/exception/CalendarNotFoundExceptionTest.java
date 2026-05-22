package org.apache.fineract.portfolio.calendar.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CalendarNotFoundException obj = new CalendarNotFoundException(null);
        assertNotNull(obj);
    }
}