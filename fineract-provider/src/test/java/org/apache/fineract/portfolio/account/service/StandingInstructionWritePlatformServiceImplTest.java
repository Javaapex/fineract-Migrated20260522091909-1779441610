package org.apache.fineract.portfolio.account.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StandingInstructionWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        StandingInstructionWritePlatformServiceImpl obj = new StandingInstructionWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}