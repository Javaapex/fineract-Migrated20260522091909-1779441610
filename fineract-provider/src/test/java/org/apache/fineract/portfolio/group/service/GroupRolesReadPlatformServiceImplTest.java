package org.apache.fineract.portfolio.group.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupRolesReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GroupRolesReadPlatformServiceImpl obj = new GroupRolesReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}