package org.apache.fineract.infrastructure.reportmailingjob.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportMailingJobConfigurationReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ReportMailingJobConfigurationReadPlatformServiceImpl obj = new ReportMailingJobConfigurationReadPlatformServiceImpl(null);
        assertNotNull(obj);
    }
}