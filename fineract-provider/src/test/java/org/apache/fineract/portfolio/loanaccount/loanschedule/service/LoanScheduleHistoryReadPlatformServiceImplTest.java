package org.apache.fineract.portfolio.loanaccount.loanschedule.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanScheduleHistoryReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanScheduleHistoryReadPlatformServiceImpl obj = new LoanScheduleHistoryReadPlatformServiceImpl(null, null);
        assertNotNull(obj);
    }
}