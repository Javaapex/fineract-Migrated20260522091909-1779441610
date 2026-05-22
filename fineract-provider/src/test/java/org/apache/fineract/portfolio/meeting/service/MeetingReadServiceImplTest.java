package org.apache.fineract.portfolio.meeting.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingReadServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MeetingReadServiceImpl obj = new MeetingReadServiceImpl();
        assertNotNull(obj);
    }
}