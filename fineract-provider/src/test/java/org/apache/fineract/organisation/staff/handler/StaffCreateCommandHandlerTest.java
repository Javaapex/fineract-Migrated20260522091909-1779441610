package org.apache.fineract.organisation.staff.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffCreateCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        StaffCreateCommandHandler obj = new StaffCreateCommandHandler();
        assertNotNull(obj);
    }
}