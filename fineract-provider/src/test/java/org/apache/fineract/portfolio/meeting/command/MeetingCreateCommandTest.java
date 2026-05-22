package org.apache.fineract.portfolio.meeting.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingCreateCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MeetingCreateCommand obj = new MeetingCreateCommand();
        assertNotNull(obj);
    }
}