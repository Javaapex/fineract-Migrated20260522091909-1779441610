package org.apache.fineract.infrastructure.jobs;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ScheduledJobRunnerConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ScheduledJobRunnerConfig obj = new ScheduledJobRunnerConfig();
        assertNotNull(obj);
    }
}