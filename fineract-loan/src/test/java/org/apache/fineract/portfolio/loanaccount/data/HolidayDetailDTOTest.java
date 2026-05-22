package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HolidayDetailDTOTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        HolidayDetailDTO obj = new HolidayDetailDTO(null, null, null);
        assertNotNull(obj);
        obj.isHolidayEnabled();
        obj.getHolidays();
        obj.getWorkingDays();
        obj.isAllowTransactionsOnHoliday();
        obj.isAllowTransactionsOnNonWorkingDay();
    }
}