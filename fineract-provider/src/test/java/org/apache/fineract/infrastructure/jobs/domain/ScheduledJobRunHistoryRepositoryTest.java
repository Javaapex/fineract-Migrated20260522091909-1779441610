package org.apache.fineract.infrastructure.jobs.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ScheduledJobRunHistoryRepositoryTest {

    @Test
    @DisplayName("Test interface exists")
    void testInterfaceExists() throws Exception {
        assertNotNull(ScheduledJobRunHistoryRepository.class);
    }
}