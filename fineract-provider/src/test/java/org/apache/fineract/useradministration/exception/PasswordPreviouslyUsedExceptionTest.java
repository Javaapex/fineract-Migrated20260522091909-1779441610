package org.apache.fineract.useradministration.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PasswordPreviouslyUsedExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PasswordPreviouslyUsedException obj = new PasswordPreviouslyUsedException();
        assertNotNull(obj);
    }
}