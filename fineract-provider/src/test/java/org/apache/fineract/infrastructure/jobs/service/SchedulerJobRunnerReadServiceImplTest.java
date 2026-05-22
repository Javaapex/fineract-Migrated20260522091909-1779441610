package org.apache.fineract.infrastructure.jobs.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SchedulerJobRunnerReadServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SchedulerJobRunnerReadServiceImpl obj = new SchedulerJobRunnerReadServiceImpl(null, null, null, null, null);
        assertNotNull(obj);
        obj.isUpdatesAllowed();
    }
}