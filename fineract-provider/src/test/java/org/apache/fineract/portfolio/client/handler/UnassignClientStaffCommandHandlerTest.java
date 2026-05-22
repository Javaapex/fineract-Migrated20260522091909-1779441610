package org.apache.fineract.portfolio.client.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UnassignClientStaffCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UnassignClientStaffCommandHandler obj = new UnassignClientStaffCommandHandler(null);
        assertNotNull(obj);
    }
}