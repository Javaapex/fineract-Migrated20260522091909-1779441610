package org.apache.fineract.portfolio.meeting.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingDeleteCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MeetingDeleteCommand obj = new MeetingDeleteCommand();
        assertNotNull(obj);
    }
}