package org.apache.fineract.useradministration.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PermissionsCommandTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PermissionsCommand obj = new PermissionsCommand(null, null);
        assertNotNull(obj);
        obj.getPermissions();
    }
}