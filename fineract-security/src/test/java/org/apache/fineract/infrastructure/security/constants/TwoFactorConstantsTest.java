package org.apache.fineract.infrastructure.security.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TwoFactorConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(TwoFactorConstants.class);
        assertNotNull(TwoFactorConstants.ACCESSTOKEN_RESOURCE_NAME);
        assertNotNull(TwoFactorConstants.SMS_DELIVERY_METHOD_NAME);
        assertNotNull(TwoFactorConstants.EMAIL_DELIVERY_METHOD_NAME);
        assertNotNull(TwoFactorConstants.BYPASS_TWO_FACTOR_PERMISSION);
    }
}