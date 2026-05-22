package org.apache.fineract.useradministration.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PasswordValidationPolicyNotFoundExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PasswordValidationPolicyNotFoundException obj = new PasswordValidationPolicyNotFoundException();
        assertNotNull(obj);
    }
}