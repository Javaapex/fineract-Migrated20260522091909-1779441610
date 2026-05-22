package org.apache.fineract.useradministration.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateRolePermissionsCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateRolePermissionsCommandHandler obj = new UpdateRolePermissionsCommandHandler(null);
        assertNotNull(obj);
    }
}