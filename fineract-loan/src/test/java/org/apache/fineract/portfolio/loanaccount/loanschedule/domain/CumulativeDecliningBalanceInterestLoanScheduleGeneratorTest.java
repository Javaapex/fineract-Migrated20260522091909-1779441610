package org.apache.fineract.portfolio.loanaccount.loanschedule.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CumulativeDecliningBalanceInterestLoanScheduleGeneratorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CumulativeDecliningBalanceInterestLoanScheduleGenerator obj = new CumulativeDecliningBalanceInterestLoanScheduleGenerator(null, null, null, null);
        assertNotNull(obj);
        obj.getScheduledDateGenerator();
        obj.getPaymentPeriodsInOneYearCalculator();
    }
}