package org.apache.fineract.portfolio.meeting.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MeetingsApiResource obj = new MeetingsApiResource();
        assertNotNull(obj);
    }
}