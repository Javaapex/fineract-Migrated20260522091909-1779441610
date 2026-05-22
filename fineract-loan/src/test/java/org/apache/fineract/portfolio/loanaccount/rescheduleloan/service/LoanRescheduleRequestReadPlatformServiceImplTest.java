package org.apache.fineract.portfolio.loanaccount.rescheduleloan.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanRescheduleRequestReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanRescheduleRequestReadPlatformServiceImpl obj = new LoanRescheduleRequestReadPlatformServiceImpl(null, null, null);
        assertNotNull(obj);
    }
}