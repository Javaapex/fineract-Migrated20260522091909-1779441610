package org.apache.fineract.infrastructure.reportmailingjob.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportMailingJobRunHistoryReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ReportMailingJobRunHistoryReadPlatformServiceImpl obj = new ReportMailingJobRunHistoryReadPlatformServiceImpl(null, null, null, null);
        assertNotNull(obj);
    }
}