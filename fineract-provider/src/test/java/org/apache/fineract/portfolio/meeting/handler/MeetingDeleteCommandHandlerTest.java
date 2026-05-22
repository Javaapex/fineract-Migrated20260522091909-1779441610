package org.apache.fineract.portfolio.meeting.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingDeleteCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MeetingDeleteCommandHandler obj = new MeetingDeleteCommandHandler();
        assertNotNull(obj);
    }
}