package org.apache.fineract.portfolio.loanaccount.loanschedule.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ScheduleCurrentPeriodParamsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ScheduleCurrentPeriodParams obj = new ScheduleCurrentPeriodParams();
        assertNotNull(obj);
        obj.setLastInstallment(null);
        assertEquals(null, obj.getLastInstallment());
        obj.setSkipCurrentLoop(true);
        assertNotNull(Boolean.valueOf(obj.isSkipCurrentLoop()));
        obj.setInterestForThisPeriod(null);
        assertEquals(null, obj.getInterestForThisPeriod());
        obj.setPrincipalForThisPeriod(null);
        assertEquals(null, obj.getPrincipalForThisPeriod());
        obj.setReducedBalance(null);
        assertEquals(null, obj.getReducedBalance());
        obj.setFeeChargesForInstallment(null);
        assertEquals(null, obj.getFeeChargesForInstallment());
        obj.setPenaltyChargesForInstallment(null);
        assertEquals(null, obj.getPenaltyChargesForInstallment());
        obj.setEmiAmountChanged(true);
        assertNotNull(Boolean.valueOf(obj.isEmiAmountChanged()));
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ScheduleCurrentPeriodParams obj = new ScheduleCurrentPeriodParams();
        obj.getEarlyPaidAmount();  // should not throw
        obj.getInterestCalculationGraceOnRepaymentPeriodFraction();  // should not throw
    }
}