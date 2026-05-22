package org.apache.fineract.portfolio.loanaccount.rescheduleloan.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanRescheduleRequestWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanRescheduleRequestWritePlatformServiceImpl obj = new LoanRescheduleRequestWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}