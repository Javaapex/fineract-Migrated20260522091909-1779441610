package org.apache.fineract.portfolio.loanaccount.loanschedule.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CumulativeFlatInterestLoanScheduleGeneratorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CumulativeFlatInterestLoanScheduleGenerator obj = new CumulativeFlatInterestLoanScheduleGenerator(null, null, null, null);
        assertNotNull(obj);
        obj.getScheduledDateGenerator();
        obj.getPaymentPeriodsInOneYearCalculator();
    }
}