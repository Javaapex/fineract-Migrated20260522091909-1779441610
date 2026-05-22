package org.apache.fineract.organisation.holiday.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteHolidayCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DeleteHolidayCommandHandler obj = new DeleteHolidayCommandHandler(null);
        assertNotNull(obj);
    }
}