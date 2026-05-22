package org.apache.fineract.portfolio.account.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StandingInstructionHistoryReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        StandingInstructionHistoryReadPlatformServiceImpl obj = new StandingInstructionHistoryReadPlatformServiceImpl(null, null, null, null);
        assertNotNull(obj);
    }
}