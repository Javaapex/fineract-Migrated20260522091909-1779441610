package org.apache.fineract.infrastructure.dataqueries.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportParameterUsageTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ReportParameterUsage obj = new ReportParameterUsage(null, null, null);
        assertNotNull(obj);
        obj.hashCode();
        obj.hasIdOf();
        obj.hasParameterIdOf();
        obj.getReportParameterName();
    }
}