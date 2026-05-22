package org.apache.fineract.infrastructure.bulkimport.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UserConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(UserConstants.class);
        assertNotNull(UserConstants.OFFICE_NAME_COL);
        assertNotNull(UserConstants.STAFF_NAME_COL);
        assertNotNull(UserConstants.USER_NAME_COL);
        assertNotNull(UserConstants.FIRST_NAME_COL);
        assertNotNull(UserConstants.LAST_NAME_COL);
        assertNotNull(UserConstants.EMAIL_COL);
        assertNotNull(UserConstants.AUTO_GEN_PW_COL);
        assertNotNull(UserConstants.OVERRIDE_PW_EXPIRY_POLICY_COL);
        assertNotNull(UserConstants.STATUS_COL);
        assertNotNull(UserConstants.ROLE_NAME_START_COL);
        assertNotNull(UserConstants.ROLE_NAME_END_COL);
    }
}