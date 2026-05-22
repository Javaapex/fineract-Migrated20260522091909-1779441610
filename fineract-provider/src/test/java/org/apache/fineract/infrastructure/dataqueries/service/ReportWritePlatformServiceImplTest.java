package org.apache.fineract.infrastructure.dataqueries.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ReportWritePlatformServiceImpl obj = new ReportWritePlatformServiceImpl(null, null, null, null, null, null, null);
        assertNotNull(obj);
    }
}