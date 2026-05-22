package org.apache.fineract.organisation.holiday.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HolidayDataValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        HolidayDataValidator obj = new HolidayDataValidator(null);
        assertNotNull(obj);
    }
}