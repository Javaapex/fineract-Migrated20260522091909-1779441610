package org.apache.fineract.portfolio.calendar.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarEntityTypeNotSupportedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CalendarEntityTypeNotSupportedException obj = new CalendarEntityTypeNotSupportedException(null);
        assertNotNull(obj);
    }
}