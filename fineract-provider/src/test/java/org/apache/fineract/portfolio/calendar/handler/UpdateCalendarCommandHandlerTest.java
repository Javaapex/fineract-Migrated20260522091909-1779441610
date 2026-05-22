package org.apache.fineract.portfolio.calendar.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateCalendarCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateCalendarCommandHandler obj = new UpdateCalendarCommandHandler(null);
        assertNotNull(obj);
    }
}