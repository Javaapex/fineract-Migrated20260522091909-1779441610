package org.apache.fineract.infrastructure.reportmailingjob.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportMailingJobReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ReportMailingJobReadPlatformServiceImpl obj = new ReportMailingJobReadPlatformServiceImpl(null, null, null, null);
        assertNotNull(obj);
    }
}