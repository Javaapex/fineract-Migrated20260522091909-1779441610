package org.apache.fineract.portfolio.calendar.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CalendarRepositoryWrapper obj = new CalendarRepositoryWrapper(null);
        assertNotNull(obj);
    }
}