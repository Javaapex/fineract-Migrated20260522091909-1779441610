package org.apache.fineract.portfolio.calendar.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CalendarWritePlatformServiceJpaRepositoryImpl obj = new CalendarWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}