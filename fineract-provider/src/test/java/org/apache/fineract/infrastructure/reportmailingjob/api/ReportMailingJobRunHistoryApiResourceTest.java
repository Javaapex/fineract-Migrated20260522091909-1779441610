package org.apache.fineract.infrastructure.reportmailingjob.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportMailingJobRunHistoryApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ReportMailingJobRunHistoryApiResource obj = new ReportMailingJobRunHistoryApiResource();
        assertNotNull(obj);
    }
}