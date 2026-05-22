package org.apache.fineract.portfolio.client.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteClientIdentifierCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DeleteClientIdentifierCommandHandler obj = new DeleteClientIdentifierCommandHandler(null);
        assertNotNull(obj);
    }
}