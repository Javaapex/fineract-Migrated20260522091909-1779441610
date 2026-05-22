package org.apache.fineract.useradministration.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RolePermissionsDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        RolePermissionsData obj = new RolePermissionsData(null, null, null, null, null);
        assertNotNull(obj);
    }
}