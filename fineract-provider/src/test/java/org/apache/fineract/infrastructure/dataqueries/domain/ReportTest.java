package org.apache.fineract.infrastructure.dataqueries.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        Report obj = new Report(null, null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.isCoreReport();
        obj.getReportName();
        obj.getReportParameterUsages();
    }
}