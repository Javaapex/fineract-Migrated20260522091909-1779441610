package org.apache.fineract.portfolio.calendar.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarCommandTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CalendarCommand obj = new CalendarCommand(null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
    }
}