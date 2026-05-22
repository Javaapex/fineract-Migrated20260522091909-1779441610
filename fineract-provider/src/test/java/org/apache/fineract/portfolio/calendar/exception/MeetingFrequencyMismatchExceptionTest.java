package org.apache.fineract.portfolio.calendar.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingFrequencyMismatchExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        MeetingFrequencyMismatchException obj = new MeetingFrequencyMismatchException(null, null, null);
        assertNotNull(obj);
    }
}