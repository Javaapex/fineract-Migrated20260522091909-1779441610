package org.apache.fineract.portfolio.loanaccount.rescheduleloan.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanReschedulePreviewPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanReschedulePreviewPlatformServiceImpl obj = new LoanReschedulePreviewPlatformServiceImpl();
        assertNotNull(obj);
    }
}