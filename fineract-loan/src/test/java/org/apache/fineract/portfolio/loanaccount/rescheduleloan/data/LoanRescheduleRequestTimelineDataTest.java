package org.apache.fineract.portfolio.loanaccount.rescheduleloan.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanRescheduleRequestTimelineDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanRescheduleRequestTimelineData obj = new LoanRescheduleRequestTimelineData(null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
    }
}