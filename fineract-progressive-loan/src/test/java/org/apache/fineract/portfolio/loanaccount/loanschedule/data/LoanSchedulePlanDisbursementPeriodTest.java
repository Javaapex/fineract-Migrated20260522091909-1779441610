package org.apache.fineract.portfolio.loanaccount.loanschedule.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanSchedulePlanDisbursementPeriodTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanSchedulePlanDisbursementPeriod obj = new LoanSchedulePlanDisbursementPeriod();
        assertNotNull(obj);
    }
}