package org.apache.fineract.useradministration.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PasswordPreferencesApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PasswordPreferencesApiResource obj = new PasswordPreferencesApiResource();
        assertNotNull(obj);
    }
}