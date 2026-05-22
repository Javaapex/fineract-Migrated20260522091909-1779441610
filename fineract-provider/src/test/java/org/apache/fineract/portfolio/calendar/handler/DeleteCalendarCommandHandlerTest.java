package org.apache.fineract.portfolio.calendar.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteCalendarCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DeleteCalendarCommandHandler obj = new DeleteCalendarCommandHandler(null);
        assertNotNull(obj);
    }
}