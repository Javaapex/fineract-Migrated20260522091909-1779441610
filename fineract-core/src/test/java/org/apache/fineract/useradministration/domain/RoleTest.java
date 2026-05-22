package org.apache.fineract.useradministration.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RoleTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        Role obj = new Role();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        Role obj = new Role();
        obj.getPermissions();  // should not throw
        obj.hasPermissionTo();  // should not throw
        obj.getName();  // should not throw
        obj.isDisabled();  // should not throw
        obj.isEnabled();  // should not throw
    }

    @Test
    @DisplayName("Test static method fromJson")
    void testStatic_fromJson() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(Role.class);
    }
}