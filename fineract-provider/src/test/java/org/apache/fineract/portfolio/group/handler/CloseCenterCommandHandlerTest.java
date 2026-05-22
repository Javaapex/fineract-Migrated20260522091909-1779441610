package org.apache.fineract.portfolio.group.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CloseCenterCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CloseCenterCommandHandler obj = new CloseCenterCommandHandler(null);
        assertNotNull(obj);
    }
}