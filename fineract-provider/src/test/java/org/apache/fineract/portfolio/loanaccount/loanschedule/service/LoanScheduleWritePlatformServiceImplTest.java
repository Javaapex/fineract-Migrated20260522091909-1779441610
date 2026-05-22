package org.apache.fineract.portfolio.loanaccount.loanschedule.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanScheduleWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanScheduleWritePlatformServiceImpl obj = new LoanScheduleWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}