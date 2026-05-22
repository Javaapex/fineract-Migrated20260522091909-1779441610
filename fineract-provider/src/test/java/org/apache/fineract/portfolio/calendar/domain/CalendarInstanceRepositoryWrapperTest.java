package org.apache.fineract.portfolio.calendar.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarInstanceRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CalendarInstanceRepositoryWrapper obj = new CalendarInstanceRepositoryWrapper(null);
        assertNotNull(obj);
    }
}