package org.apache.fineract.portfolio.meeting.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        MeetingNotFoundException obj = new MeetingNotFoundException(null);
        assertNotNull(obj);
    }
}