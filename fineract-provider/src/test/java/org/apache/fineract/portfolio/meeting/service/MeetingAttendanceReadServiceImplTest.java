package org.apache.fineract.portfolio.meeting.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingAttendanceReadServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MeetingAttendanceReadServiceImpl obj = new MeetingAttendanceReadServiceImpl();
        assertNotNull(obj);
    }
}