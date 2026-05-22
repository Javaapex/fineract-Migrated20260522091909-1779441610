package org.apache.fineract.organisation.holiday.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HolidayRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        HolidayRepositoryWrapper obj = new HolidayRepositoryWrapper(null);
        assertNotNull(obj);
        obj.isHoliday();
    }
}