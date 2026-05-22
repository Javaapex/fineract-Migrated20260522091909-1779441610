package org.apache.fineract.organisation.holiday.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HolidayDateExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        HolidayDateException obj = new HolidayDateException(null, null, null);
        assertNotNull(obj);
    }
}