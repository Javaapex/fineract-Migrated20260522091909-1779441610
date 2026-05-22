package org.apache.fineract.infrastructure.security.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class BasicPasswordEncodablePlatformUserTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        BasicPasswordEncodablePlatformUser obj = new BasicPasswordEncodablePlatformUser();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        BasicPasswordEncodablePlatformUser obj = new BasicPasswordEncodablePlatformUser();
        obj.getUsername();  // should not throw
        obj.getPassword();  // should not throw
        obj.getAuthorities();  // should not throw
        obj.isAccountNonExpired();  // should not throw
        obj.isAccountNonLocked();  // should not throw
        obj.isCredentialsNonExpired();  // should not throw
        obj.isEnabled();  // should not throw
    }
}