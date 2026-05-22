package org.apache.fineract.useradministration.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PasswordValidationPolicyDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PasswordValidationPolicyData obj = new PasswordValidationPolicyData(null, null, null, null);
        assertNotNull(obj);
    }
}