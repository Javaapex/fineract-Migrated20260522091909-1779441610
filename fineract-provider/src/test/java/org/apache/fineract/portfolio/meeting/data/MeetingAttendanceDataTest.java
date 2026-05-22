package org.apache.fineract.portfolio.meeting.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingAttendanceDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MeetingAttendanceData obj = new MeetingAttendanceData();
        assertNotNull(obj);
    }
}