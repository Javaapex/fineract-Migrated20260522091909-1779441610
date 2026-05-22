package org.apache.fineract.infrastructure.campaigns.email.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailConfigurationSMTPUsernameNotValidTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        EmailConfigurationSMTPUsernameNotValid obj = new EmailConfigurationSMTPUsernameNotValid(null);
        assertNotNull(obj);
    }
}