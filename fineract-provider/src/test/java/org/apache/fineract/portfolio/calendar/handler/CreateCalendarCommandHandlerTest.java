package org.apache.fineract.portfolio.calendar.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateCalendarCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateCalendarCommandHandler obj = new CreateCalendarCommandHandler(null);
        assertNotNull(obj);
    }
}