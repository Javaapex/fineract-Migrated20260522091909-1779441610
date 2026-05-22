package org.apache.fineract.portfolio.loanaccount.loanschedule.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RecalculatedScheduleTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        RecalculatedSchedule obj = new RecalculatedSchedule(null, null);
        assertNotNull(obj);
        obj.getLoanScheduleModel();
        obj.getInstallmentNumber();
    }
}