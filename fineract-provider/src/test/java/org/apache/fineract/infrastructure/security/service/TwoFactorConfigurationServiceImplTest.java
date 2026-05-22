package org.apache.fineract.infrastructure.security.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TwoFactorConfigurationServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TwoFactorConfigurationServiceImpl obj = new TwoFactorConfigurationServiceImpl(null);
        assertNotNull(obj);
        obj.isSMSEnabled();
        obj.getSMSProviderId();
        obj.getSmsText();
        obj.isEmailEnabled();
        obj.getEmailSubject();
        obj.getEmailBody();
        obj.getFormattedEmailSubjectFor();
        obj.getFormattedEmailBodyFor();
        obj.getFormattedSmsTextFor();
        obj.getOTPTokenLength();
    }
}