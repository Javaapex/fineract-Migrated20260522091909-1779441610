package org.apache.fineract.useradministration.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AppUserConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(AppUserConstants.class);
        assertNotNull(AppUserConstants.PASSWORD);
        assertNotNull(AppUserConstants.REPEAT_PASSWORD);
        assertNotNull(AppUserConstants.PASSWORD_NEVER_EXPIRES);
        assertNotNull(AppUserConstants.IS_LOGIN_RETRIES_ENABLED);
        assertNotNull(AppUserConstants.IS_PASSWORD_RESET_ALLOWED);
        assertNotNull(AppUserConstants.SYSTEM_USER_NAME);
        assertNotNull(AppUserConstants.ADMIN_USER_ID);
        assertNotNull(AppUserConstants.SYSTEM_USER_ID);
    }
}