package org.apache.fineract.infrastructure.security.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AuthenticatedOauthUserDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AuthenticatedOauthUserData obj = new AuthenticatedOauthUserData();
        assertNotNull(obj);
    }
}