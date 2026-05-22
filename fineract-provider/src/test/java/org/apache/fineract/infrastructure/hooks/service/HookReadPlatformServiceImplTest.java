package org.apache.fineract.infrastructure.hooks.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HookReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        HookReadPlatformServiceImpl obj = new HookReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}