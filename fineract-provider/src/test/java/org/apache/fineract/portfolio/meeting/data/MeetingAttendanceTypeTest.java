package org.apache.fineract.portfolio.meeting.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingAttendanceTypeTest {

    @Test
    @DisplayName("Test MeetingAttendanceType enum values")
    void testValues() throws Exception {
        MeetingAttendanceType[] vals = MeetingAttendanceType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (MeetingAttendanceType v : vals) {
            assertEquals(v, MeetingAttendanceType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (MeetingAttendanceType v : MeetingAttendanceType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (MeetingAttendanceType v : MeetingAttendanceType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (MeetingAttendanceType v : MeetingAttendanceType.values()) {
            assertNotNull(v.fromInt());
        }
    }
}