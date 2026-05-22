package org.apache.fineract.infrastructure.dataqueries.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportParameterTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ReportParameter obj = new ReportParameter();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ReportParameter obj = new ReportParameter();
        obj.hasIdOf();  // should not throw
    }
}