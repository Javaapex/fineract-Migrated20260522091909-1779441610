package org.apache.fineract.portfolio.meeting.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingCreateRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MeetingCreateRequest obj = new MeetingCreateRequest();
        assertNotNull(obj);
    }
}