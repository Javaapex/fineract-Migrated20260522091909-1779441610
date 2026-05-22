package org.apache.fineract.useradministration.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PasswordValidationPolicyReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PasswordValidationPolicyReadPlatformServiceImpl obj = new PasswordValidationPolicyReadPlatformServiceImpl(null, null);
        assertNotNull(obj);
    }
}