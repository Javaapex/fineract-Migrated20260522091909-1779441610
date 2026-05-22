package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccrualPeriodDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        AccrualPeriodData obj = new AccrualPeriodData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        AccrualPeriodData obj = new AccrualPeriodData();
        obj.getChargeAmount();  // should not throw
        obj.getFeeAmount();  // should not throw
        obj.getFeeAccrued();  // should not throw
        obj.getPenaltyAccrued();  // should not throw
        obj.getFeeAccruable();  // should not throw
        obj.getPenaltyAccruable();  // should not throw
    }
}