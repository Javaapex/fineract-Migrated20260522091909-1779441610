package org.apache.fineract.portfolio.client.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AssignClientStaffCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AssignClientStaffCommandHandler obj = new AssignClientStaffCommandHandler(null);
        assertNotNull(obj);
    }
}