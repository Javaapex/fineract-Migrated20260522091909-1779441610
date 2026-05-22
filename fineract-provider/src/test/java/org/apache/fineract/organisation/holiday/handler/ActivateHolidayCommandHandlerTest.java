package org.apache.fineract.organisation.holiday.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ActivateHolidayCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ActivateHolidayCommandHandler obj = new ActivateHolidayCommandHandler(null);
        assertNotNull(obj);
    }
}