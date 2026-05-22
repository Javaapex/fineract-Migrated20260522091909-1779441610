package org.apache.fineract.infrastructure.campaigns.email.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailConfigurationValidatorTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(EmailConfigurationValidator.class);
        assertNotNull(EmailConfigurationValidator.EMAIL_REGEX);
        assertNotNull(EmailConfigurationValidator.EMAIL_PATTERN);
        assertNotNull(EmailConfigurationValidator.supportedParams);
    }
}