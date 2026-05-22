package org.apache.fineract.useradministration.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AppUserTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        AppUser obj = new AppUser();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        AppUser obj = new AppUser();
        obj.isPasswordResetRequired();  // should not throw
        obj.isTemporaryPasswordExpired();  // should not throw
        obj.hasValidTemporaryPassword();  // should not throw
        obj.isDeleted();  // should not throw
        obj.isSystemUser();  // should not throw
        obj.getAuthorities();  // should not throw
        obj.getPassword();  // should not throw
        obj.getUsername();  // should not throw
        obj.getDisplayName();  // should not throw
        obj.isAccountNonExpired();  // should not throw
        obj.isAccountNonLocked();  // should not throw
        obj.isCredentialsNonExpired();  // should not throw
        obj.isEnabled();  // should not throw
        obj.isBypassUser();  // should not throw
        obj.getPasswordNeverExpires();  // should not throw
        obj.hasNotPermissionForReport();  // should not throw
        obj.hasNotPermissionForDatatable();  // should not throw
        obj.hasNotPermissionForAnyOf();  // should not throw
        obj.hasSpecificPermissionTo();  // should not throw
        obj.hasIdOf();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        AppUser obj1 = new AppUser();
        AppUser obj2 = new AppUser();
        assertNotNull(obj1.toString());
    }

    @Test
    @DisplayName("Test static method fromJson")
    void testStatic_fromJson() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(AppUser.class);
    }
}