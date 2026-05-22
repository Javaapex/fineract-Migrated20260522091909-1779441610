package org.apache.fineract.portfolio.calendar.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarParameterUpdateNotSupportedExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CalendarParameterUpdateNotSupportedException obj = new CalendarParameterUpdateNotSupportedException(null, null, null);
        assertNotNull(obj);
    }
}