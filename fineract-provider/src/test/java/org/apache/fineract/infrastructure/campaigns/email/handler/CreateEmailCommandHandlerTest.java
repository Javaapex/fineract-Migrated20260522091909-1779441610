package org.apache.fineract.infrastructure.campaigns.email.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateEmailCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateEmailCommandHandler obj = new CreateEmailCommandHandler(null);
        assertNotNull(obj);
    }
}