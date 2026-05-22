package org.apache.fineract.portfolio.meeting.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingDateExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        MeetingDateException obj = new MeetingDateException(null, null, null);
        assertNotNull(obj);
    }
}