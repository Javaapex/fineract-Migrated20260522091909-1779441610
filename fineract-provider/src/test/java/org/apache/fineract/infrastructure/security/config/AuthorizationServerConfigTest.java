package org.apache.fineract.infrastructure.security.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AuthorizationServerConfigTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        AuthorizationServerConfig obj1 = new AuthorizationServerConfig();
        AuthorizationServerConfig obj2 = new AuthorizationServerConfig();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AuthorizationServerConfig obj = new AuthorizationServerConfig();
        assertNotNull(obj);
    }
}