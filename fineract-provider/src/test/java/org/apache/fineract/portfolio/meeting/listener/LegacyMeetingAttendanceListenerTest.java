package org.apache.fineract.portfolio.meeting.listener;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LegacyMeetingAttendanceListenerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LegacyMeetingAttendanceListener obj = new LegacyMeetingAttendanceListener();
        assertNotNull(obj);
    }
}