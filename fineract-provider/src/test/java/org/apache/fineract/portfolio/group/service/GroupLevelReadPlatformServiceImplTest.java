package org.apache.fineract.portfolio.group.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupLevelReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GroupLevelReadPlatformServiceImpl obj = new GroupLevelReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}