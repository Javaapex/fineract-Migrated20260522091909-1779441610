package org.apache.fineract.portfolio.meeting.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingDeleteResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MeetingDeleteResponse obj = new MeetingDeleteResponse();
        assertNotNull(obj);
    }
}