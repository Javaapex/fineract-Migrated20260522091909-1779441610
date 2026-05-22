package org.apache.fineract.infrastructure.security.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CustomAuthenticationFailureHandlerTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CustomAuthenticationFailureHandler obj = new CustomAuthenticationFailureHandler();
        assertNotNull(obj);
        obj.setDefaultFailureUrl(null);
        obj.setUseForward(null);
        obj.setRedirectStrategy(null);
        obj.setAllowSessionCreation(null);
    }
}