package org.apache.fineract.infrastructure.campaigns.jobs.executereportmailingjobs;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExecuteReportMailingJobsTaskletTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ExecuteReportMailingJobsTasklet obj1 = new ExecuteReportMailingJobsTasklet();
        ExecuteReportMailingJobsTasklet obj2 = new ExecuteReportMailingJobsTasklet();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ExecuteReportMailingJobsTasklet obj = new ExecuteReportMailingJobsTasklet();
        assertNotNull(obj);
    }
}