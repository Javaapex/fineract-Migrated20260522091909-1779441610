package org.apache.fineract.adhocquery.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportRunFrequencyTest {

    @Test
    @DisplayName("Test ReportRunFrequency enum values")
    void testValues() throws Exception {
        ReportRunFrequency[] vals = ReportRunFrequency.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ReportRunFrequency v : vals) {
            assertEquals(v, ReportRunFrequency.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (ReportRunFrequency v : ReportRunFrequency.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (ReportRunFrequency v : ReportRunFrequency.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromId")
    void test_fromId() throws Exception {
        for (ReportRunFrequency v : ReportRunFrequency.values()) {
            assertNotNull(v.fromId());
        }
    }
}