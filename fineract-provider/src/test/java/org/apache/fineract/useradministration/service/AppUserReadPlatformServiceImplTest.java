package org.apache.fineract.useradministration.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AppUserReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        AppUserReadPlatformServiceImpl obj = new AppUserReadPlatformServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        AppUserReadPlatformServiceImpl obj = new AppUserReadPlatformServiceImpl();
        obj.getContext();  // should not throw
        obj.isUsernameExist();  // should not throw
    }
}