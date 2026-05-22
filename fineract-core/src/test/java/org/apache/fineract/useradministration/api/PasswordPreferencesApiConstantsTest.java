package org.apache.fineract.useradministration.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PasswordPreferencesApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(PasswordPreferencesApiConstants.class);
        assertNotNull(PasswordPreferencesApiConstants.RESOURCE_NAME);
        assertNotNull(PasswordPreferencesApiConstants.ENTITY_NAME);
        assertNotNull(PasswordPreferencesApiConstants.DESCRIPTION);
        assertNotNull(PasswordPreferencesApiConstants.ACTIVE);
        assertNotNull(PasswordPreferencesApiConstants.ID_PARAM_NAME);
        assertNotNull(PasswordPreferencesApiConstants.VALIDATION_POLICY_ID);
    }
}