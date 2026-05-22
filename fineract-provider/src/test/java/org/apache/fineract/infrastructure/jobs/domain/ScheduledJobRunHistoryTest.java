package org.apache.fineract.infrastructure.jobs.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ScheduledJobRunHistoryTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ScheduledJobRunHistory obj = new ScheduledJobRunHistory(null, null, null, null, null, null, null, null);
        assertNotNull(obj);
    }
}