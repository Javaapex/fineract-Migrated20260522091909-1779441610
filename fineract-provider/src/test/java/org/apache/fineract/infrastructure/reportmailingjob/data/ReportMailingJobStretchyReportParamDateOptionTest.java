package org.apache.fineract.infrastructure.reportmailingjob.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReportMailingJobStretchyReportParamDateOptionTest {

    @Test
    @DisplayName("Test ReportMailingJobStretchyReportParamDateOption enum values")
    void testValues() throws Exception {
        ReportMailingJobStretchyReportParamDateOption[] vals = ReportMailingJobStretchyReportParamDateOption.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ReportMailingJobStretchyReportParamDateOption v : vals) {
            assertEquals(v, ReportMailingJobStretchyReportParamDateOption.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test newInstance")
    void test_newInstance() throws Exception {
        for (ReportMailingJobStretchyReportParamDateOption v : ReportMailingJobStretchyReportParamDateOption.values()) {
            assertNotNull(v.newInstance());
        }
    }

    @Test
    @DisplayName("Test newInstance")
    void test_newInstance() throws Exception {
        for (ReportMailingJobStretchyReportParamDateOption v : ReportMailingJobStretchyReportParamDateOption.values()) {
            assertNotNull(v.newInstance());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (ReportMailingJobStretchyReportParamDateOption v : ReportMailingJobStretchyReportParamDateOption.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (ReportMailingJobStretchyReportParamDateOption v : ReportMailingJobStretchyReportParamDateOption.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getId")
    void test_getId() throws Exception {
        for (ReportMailingJobStretchyReportParamDateOption v : ReportMailingJobStretchyReportParamDateOption.values()) {
            assertNotNull(v.getId());
        }
    }
}