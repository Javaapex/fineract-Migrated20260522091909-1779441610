package org.apache.fineract.infrastructure.security.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AuthenticationApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AuthenticationApiResource obj = new AuthenticationApiResource();
        assertNotNull(obj);
    }
}