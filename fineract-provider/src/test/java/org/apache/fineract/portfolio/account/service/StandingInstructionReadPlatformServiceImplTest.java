package org.apache.fineract.portfolio.account.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StandingInstructionReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        StandingInstructionReadPlatformServiceImpl obj = new StandingInstructionReadPlatformServiceImpl(null, null, null, null, null, null, null, null);
        assertNotNull(obj);
    }
}