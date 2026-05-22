package org.apache.fineract.portfolio.loanaccount.loanschedule.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanScheduleHistoryWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanScheduleHistoryWritePlatformServiceImpl obj = new LoanScheduleHistoryWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}