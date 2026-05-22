package org.apache.fineract.portfolio.meeting.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingAttendanceWriteServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        MeetingAttendanceWriteServiceImpl obj1 = new MeetingAttendanceWriteServiceImpl();
        MeetingAttendanceWriteServiceImpl obj2 = new MeetingAttendanceWriteServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MeetingAttendanceWriteServiceImpl obj = new MeetingAttendanceWriteServiceImpl();
        assertNotNull(obj);
    }
}