package org.apache.fineract.useradministration.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DisableRoleCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DisableRoleCommandHandler obj = new DisableRoleCommandHandler(null);
        assertNotNull(obj);
    }
}