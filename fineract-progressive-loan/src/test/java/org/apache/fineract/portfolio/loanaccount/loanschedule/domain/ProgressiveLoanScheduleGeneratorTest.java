package org.apache.fineract.portfolio.loanaccount.loanschedule.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProgressiveLoanScheduleGeneratorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ProgressiveLoanScheduleGenerator obj = new ProgressiveLoanScheduleGenerator(null, null, null);
        assertNotNull(obj);
        obj.getPeriodInterestTillDate();
    }
}