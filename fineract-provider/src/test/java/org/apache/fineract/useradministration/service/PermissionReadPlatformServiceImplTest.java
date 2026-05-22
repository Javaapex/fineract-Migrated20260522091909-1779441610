package org.apache.fineract.useradministration.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PermissionReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PermissionReadPlatformServiceImpl obj = new PermissionReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}