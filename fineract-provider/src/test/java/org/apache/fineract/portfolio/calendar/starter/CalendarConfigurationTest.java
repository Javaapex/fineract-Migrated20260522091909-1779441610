package org.apache.fineract.portfolio.calendar.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CalendarConfiguration obj = new CalendarConfiguration();
        assertNotNull(obj);
    }
}