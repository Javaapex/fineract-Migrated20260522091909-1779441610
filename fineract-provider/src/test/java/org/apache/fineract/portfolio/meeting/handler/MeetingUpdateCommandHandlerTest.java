package org.apache.fineract.portfolio.meeting.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingUpdateCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MeetingUpdateCommandHandler obj = new MeetingUpdateCommandHandler();
        assertNotNull(obj);
    }
}