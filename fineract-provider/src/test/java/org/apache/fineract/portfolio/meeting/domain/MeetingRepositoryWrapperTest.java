package org.apache.fineract.portfolio.meeting.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MeetingRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        MeetingRepositoryWrapper obj = new MeetingRepositoryWrapper(null);
        assertNotNull(obj);
    }
}