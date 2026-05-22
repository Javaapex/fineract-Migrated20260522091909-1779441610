package org.apache.fineract.infrastructure.reportmailingjob.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportMailingJobWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ReportMailingJobWritePlatformServiceImpl obj = new ReportMailingJobWritePlatformServiceImpl(null, null, null, null);
        assertNotNull(obj);
    }
}