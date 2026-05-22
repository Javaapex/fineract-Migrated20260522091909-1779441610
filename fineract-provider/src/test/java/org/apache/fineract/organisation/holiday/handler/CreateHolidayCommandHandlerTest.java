package org.apache.fineract.organisation.holiday.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateHolidayCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateHolidayCommandHandler obj = new CreateHolidayCommandHandler(null);
        assertNotNull(obj);
    }
}