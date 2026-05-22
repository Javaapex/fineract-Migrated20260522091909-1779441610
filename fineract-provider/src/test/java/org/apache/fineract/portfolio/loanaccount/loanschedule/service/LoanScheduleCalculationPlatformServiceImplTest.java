package org.apache.fineract.portfolio.loanaccount.loanschedule.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanScheduleCalculationPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanScheduleCalculationPlatformServiceImpl obj = new LoanScheduleCalculationPlatformServiceImpl();
        assertNotNull(obj);
    }
}