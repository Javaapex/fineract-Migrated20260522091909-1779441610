package org.apache.fineract.portfolio.loanaccount.rescheduleloan.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanRescheduleModelRepaymentPeriodTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanRescheduleModelRepaymentPeriod obj = new LoanRescheduleModelRepaymentPeriod(null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.isNew();
    }
}