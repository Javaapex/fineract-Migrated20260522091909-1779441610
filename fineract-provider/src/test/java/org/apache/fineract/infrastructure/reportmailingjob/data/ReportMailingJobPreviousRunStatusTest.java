package org.apache.fineract.infrastructure.reportmailingjob.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportMailingJobPreviousRunStatusTest {

    @Test
    @DisplayName("Test ReportMailingJobPreviousRunStatus enum values")
    void testValues() throws Exception {
        ReportMailingJobPreviousRunStatus[] vals = ReportMailingJobPreviousRunStatus.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ReportMailingJobPreviousRunStatus v : vals) {
            assertEquals(v, ReportMailingJobPreviousRunStatus.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test newInstance")
    void test_newInstance() throws Exception {
        for (ReportMailingJobPreviousRunStatus v : ReportMailingJobPreviousRunStatus.values()) {
            assertNotNull(v.newInstance());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (ReportMailingJobPreviousRunStatus v : ReportMailingJobPreviousRunStatus.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (ReportMailingJobPreviousRunStatus v : ReportMailingJobPreviousRunStatus.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getId")
    void test_getId() throws Exception {
        for (ReportMailingJobPreviousRunStatus v : ReportMailingJobPreviousRunStatus.values()) {
            assertNotNull(v.getId());
        }
    }

    @Test
    @DisplayName("Test isSuccess")
    void test_isSuccess() throws Exception {
        for (ReportMailingJobPreviousRunStatus v : ReportMailingJobPreviousRunStatus.values()) {
            assertNotNull(v.isSuccess());
        }
    }
}