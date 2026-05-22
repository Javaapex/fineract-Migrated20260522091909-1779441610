package org.apache.fineract.useradministration.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DeleteRoleCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DeleteRoleCommandHandler obj = new DeleteRoleCommandHandler(null);
        assertNotNull(obj);
    }
}