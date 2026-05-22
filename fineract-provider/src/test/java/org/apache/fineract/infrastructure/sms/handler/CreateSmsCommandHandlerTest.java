package org.apache.fineract.infrastructure.sms.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateSmsCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateSmsCommandHandler obj = new CreateSmsCommandHandler(null);
        assertNotNull(obj);
    }
}