package org.apache.fineract.portfolio.loanaccount.loanschedule.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OverdueLoanScheduleDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        OverdueLoanScheduleData obj = new OverdueLoanScheduleData(null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.getLoanId();
        obj.getChargeId();
        obj.getDueDate();
        obj.getAmount();
        obj.getDateFormat();
        obj.getLocale();
        obj.getPeriodNumber();
    }
}