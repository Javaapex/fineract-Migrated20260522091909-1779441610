package org.apache.fineract.infrastructure.campaigns.jobs.executereportmailingjobs;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExecuteReportMailingJobsConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExecuteReportMailingJobsConfig obj = new ExecuteReportMailingJobsConfig();
        assertNotNull(obj);
    }
}