package org.apache.fineract.portfolio.client.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateClientIdentifierCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateClientIdentifierCommandHandler obj = new UpdateClientIdentifierCommandHandler(null);
        assertNotNull(obj);
    }
}