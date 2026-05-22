package org.apache.fineract.portfolio.calendar.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CalendarCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CalendarCommandFromApiJsonDeserializer obj = new CalendarCommandFromApiJsonDeserializer(null);
        assertNotNull(obj);
    }
}