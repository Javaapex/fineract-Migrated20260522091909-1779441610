package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanConvenienceDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanConvenienceData obj = new LoanConvenienceData(null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.getMaxSubmittedOnOffsetFromToday();
        obj.getMaxApprovedOnOffsetFromToday();
        obj.getMaxDisbursedOnOffsetFromToday();
        obj.getExpectedLoanTermInDays();
        obj.getActualLoanTermInDays();
        obj.getExpectedLoanTermInMonths();
        obj.getActualLoanTermInMonths();
    }
}