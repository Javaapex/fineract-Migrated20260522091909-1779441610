package org.apache.fineract.portfolio.meeting.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingCreateCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MeetingCreateCommandHandler obj = new MeetingCreateCommandHandler();
        assertNotNull(obj);
    }
}