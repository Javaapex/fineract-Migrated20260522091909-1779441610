package org.apache.fineract.portfolio.meeting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingApiConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(MeetingApiConstants.class);
        assertNotNull(MeetingApiConstants.MEETING_RESOURCE_NAME);
        assertNotNull(MeetingApiConstants.localeParamName);
        assertNotNull(MeetingApiConstants.dateFormatParamName);
        assertNotNull(MeetingApiConstants.meetingDateParamName);
        assertNotNull(MeetingApiConstants.calendarIdParamName);
        assertNotNull(MeetingApiConstants.clientsAttendanceParamName);
        assertNotNull(MeetingApiConstants.clientIdParamName);
        assertNotNull(MeetingApiConstants.attendanceTypeParamName);
        assertNotNull(MeetingApiConstants.clientsAttendance);
        assertNotNull(MeetingApiConstants.clients);
        assertNotNull(MeetingApiConstants.calendarData);
        assertNotNull(MeetingApiConstants.attendanceTypeOptions);
    }
}