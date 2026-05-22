package org.apache.fineract.portfolio.loanaccount.loanschedule.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanSchedulePlanDownPaymentPeriodTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanSchedulePlanDownPaymentPeriod obj = new LoanSchedulePlanDownPaymentPeriod();
        assertNotNull(obj);
    }
}