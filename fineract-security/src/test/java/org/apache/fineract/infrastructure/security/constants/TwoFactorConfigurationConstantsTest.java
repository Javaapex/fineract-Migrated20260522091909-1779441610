package org.apache.fineract.infrastructure.security.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TwoFactorConfigurationConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(TwoFactorConfigurationConstants.class);
        assertNotNull(TwoFactorConfigurationConstants.RESOURCE_NAME);
        assertNotNull(TwoFactorConfigurationConstants.ENABLE_EMAIL_DELIVERY);
        assertNotNull(TwoFactorConfigurationConstants.EMAIL_SUBJECT);
        assertNotNull(TwoFactorConfigurationConstants.EMAIL_BODY);
        assertNotNull(TwoFactorConfigurationConstants.ENABLE_SMS_DELIVERY);
        assertNotNull(TwoFactorConfigurationConstants.SMS_PROVIDER_ID);
        assertNotNull(TwoFactorConfigurationConstants.SMS_MESSAGE_TEXT);
        assertNotNull(TwoFactorConfigurationConstants.OTP_TOKEN_LIVE_TIME);
        assertNotNull(TwoFactorConfigurationConstants.OTP_TOKEN_LENGTH);
        assertNotNull(TwoFactorConfigurationConstants.ACCESS_TOKEN_LIVE_TIME);
        assertNotNull(TwoFactorConfigurationConstants.ACCESS_TOKEN_LIVE_TIME_EXTENDED);
        assertNotNull(TwoFactorConfigurationConstants.REQUEST_DATA_PARAMETERS);
        assertNotNull(TwoFactorConfigurationConstants.STRING_PARAMETERS);
        assertNotNull(TwoFactorConfigurationConstants.BOOLEAN_PARAMETERS);
        assertNotNull(TwoFactorConfigurationConstants.NUMBER_PARAMETERS);
    }
}