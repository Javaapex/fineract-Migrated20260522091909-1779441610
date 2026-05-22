package org.apache.fineract.infrastructure.sms.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteSmsCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DeleteSmsCommandHandler obj = new DeleteSmsCommandHandler(null);
        assertNotNull(obj);
    }
}