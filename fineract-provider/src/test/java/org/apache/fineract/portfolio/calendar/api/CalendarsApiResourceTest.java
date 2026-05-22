package org.apache.fineract.portfolio.calendar.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CalendarsApiResource obj = new CalendarsApiResource();
        assertNotNull(obj);
    }
}