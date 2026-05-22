package org.apache.fineract.portfolio.calendar.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarDropdownReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CalendarDropdownReadPlatformServiceImpl obj = new CalendarDropdownReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}