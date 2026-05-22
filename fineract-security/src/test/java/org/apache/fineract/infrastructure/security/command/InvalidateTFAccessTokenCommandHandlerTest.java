package org.apache.fineract.infrastructure.security.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvalidateTFAccessTokenCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        InvalidateTFAccessTokenCommandHandler obj = new InvalidateTFAccessTokenCommandHandler(null, null, null);
        assertNotNull(obj);
    }
}