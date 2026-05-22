package org.apache.fineract.useradministration.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RoleReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        RoleReadPlatformServiceImpl obj = new RoleReadPlatformServiceImpl(null);
        assertNotNull(obj);
    }
}