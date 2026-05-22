package org.apache.fineract.infrastructure.report.provider;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportingProcessServiceProviderTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ReportingProcessServiceProvider obj = new ReportingProcessServiceProvider(new java.util.ArrayList<>());
        assertNotNull(obj);
    }
}