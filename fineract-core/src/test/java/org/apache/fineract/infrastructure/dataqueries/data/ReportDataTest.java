package org.apache.fineract.infrastructure.dataqueries.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ReportData obj = new ReportData();
        assertNotNull(obj);
    }
}