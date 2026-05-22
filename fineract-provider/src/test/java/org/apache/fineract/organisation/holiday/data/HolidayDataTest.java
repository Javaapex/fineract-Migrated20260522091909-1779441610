package org.apache.fineract.organisation.holiday.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HolidayDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        HolidayData obj = new HolidayData();
        assertNotNull(obj);
    }
}