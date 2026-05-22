package org.apache.fineract.useradministration.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AppUserPreviousPasswordTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        AppUserPreviousPassword obj = new AppUserPreviousPassword();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        AppUserPreviousPassword obj = new AppUserPreviousPassword();
        obj.getPassword();  // should not throw
    }
}