package org.apache.fineract.infrastructure.security.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PasswordResetRequiredExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PasswordResetRequiredException obj = new PasswordResetRequiredException(null);
        assertNotNull(obj);
        obj.getAuthenticatedUserData();
    }
}