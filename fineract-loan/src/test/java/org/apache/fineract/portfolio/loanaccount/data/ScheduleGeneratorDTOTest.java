package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ScheduleGeneratorDTOTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ScheduleGeneratorDTO obj = new ScheduleGeneratorDTO(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.getLoanScheduleFactory();
        obj.getCurrency();
        obj.getCalculatedRepaymentsStartingFromDate();
        obj.getCalendarInstanceForInterestRecalculation();
        obj.getRecalculateFrom();
        obj.getRecalculateTill();
        obj.getOverdurPenaltyWaitPeriod();
        obj.getPenaltyWaitPeriod();
        obj.getHolidayDetailDTO();
        obj.getCompoundingCalendarInstance();
    }
}