package org.apache.fineract.infrastructure.dataqueries.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportParameterDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ReportParameterData obj = new ReportParameterData(null, null, null, null);
        assertNotNull(obj);
    }
}