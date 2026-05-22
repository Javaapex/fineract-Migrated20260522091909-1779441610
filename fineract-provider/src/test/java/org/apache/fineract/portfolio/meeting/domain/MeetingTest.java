package org.apache.fineract.portfolio.meeting.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        Meeting obj = new Meeting();
        assertNotNull(obj);
    }
}