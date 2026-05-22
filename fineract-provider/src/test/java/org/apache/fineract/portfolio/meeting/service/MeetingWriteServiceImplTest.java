package org.apache.fineract.portfolio.meeting.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingWriteServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MeetingWriteServiceImpl obj = new MeetingWriteServiceImpl();
        assertNotNull(obj);
    }
}