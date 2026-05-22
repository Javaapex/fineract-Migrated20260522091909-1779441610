package org.apache.fineract.infrastructure.dataqueries.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportTypeTest {

    @Test
    @DisplayName("Test ReportType enum values")
    void testValues() throws Exception {
        ReportType[] vals = ReportType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ReportType v : vals) {
            assertEquals(v, ReportType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (ReportType v : ReportType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test isValidType")
    void test_isValidType() throws Exception {
        for (ReportType v : ReportType.values()) {
            assertNotNull(v.isValidType());
        }
    }

    @Test
    @DisplayName("Test fromValue")
    void test_fromValue() throws Exception {
        for (ReportType v : ReportType.values()) {
            assertNotNull(v.fromValue());
        }
    }
}