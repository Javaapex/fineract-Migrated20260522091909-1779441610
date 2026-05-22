package org.apache.fineract.organisation.holiday.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class HolidayNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        HolidayNotFoundException obj = new HolidayNotFoundException(null);
        assertNotNull(obj);
    }
}