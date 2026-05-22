package org.apache.fineract.portfolio.client.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateClientCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateClientCommandHandler obj = new CreateClientCommandHandler(null);
        assertNotNull(obj);
    }
}