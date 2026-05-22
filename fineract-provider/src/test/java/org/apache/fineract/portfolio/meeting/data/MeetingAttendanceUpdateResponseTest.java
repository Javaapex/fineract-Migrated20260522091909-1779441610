package org.apache.fineract.portfolio.meeting.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingAttendanceUpdateResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MeetingAttendanceUpdateResponse obj = new MeetingAttendanceUpdateResponse();
        assertNotNull(obj);
    }
}