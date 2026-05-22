package org.apache.fineract.portfolio.client.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreateClientIdentifierCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreateClientIdentifierCommandHandler obj = new CreateClientIdentifierCommandHandler(null);
        assertNotNull(obj);
    }
}