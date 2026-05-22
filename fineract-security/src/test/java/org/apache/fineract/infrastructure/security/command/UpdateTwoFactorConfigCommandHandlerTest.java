package org.apache.fineract.infrastructure.security.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateTwoFactorConfigCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateTwoFactorConfigCommandHandler obj = new UpdateTwoFactorConfigCommandHandler(null, null);
        assertNotNull(obj);
    }
}