package org.apache.fineract.portfolio.meeting.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingNotSupportedResourceExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        MeetingNotSupportedResourceException obj = new MeetingNotSupportedResourceException(null, null);
        assertNotNull(obj);
    }
}