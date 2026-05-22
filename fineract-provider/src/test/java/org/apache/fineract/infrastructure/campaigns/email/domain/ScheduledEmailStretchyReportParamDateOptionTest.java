package org.apache.fineract.infrastructure.campaigns.email.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ScheduledEmailStretchyReportParamDateOptionTest {

    @Test
    @DisplayName("Test ScheduledEmailStretchyReportParamDateOption enum values")
    void testValues() throws Exception {
        ScheduledEmailStretchyReportParamDateOption[] vals = ScheduledEmailStretchyReportParamDateOption.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ScheduledEmailStretchyReportParamDateOption v : vals) {
            assertEquals(v, ScheduledEmailStretchyReportParamDateOption.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test instance")
    void test_instance() throws Exception {
        for (ScheduledEmailStretchyReportParamDateOption v : ScheduledEmailStretchyReportParamDateOption.values()) {
            assertNotNull(v.instance());
        }
    }

    @Test
    @DisplayName("Test instance")
    void test_instance() throws Exception {
        for (ScheduledEmailStretchyReportParamDateOption v : ScheduledEmailStretchyReportParamDateOption.values()) {
            assertNotNull(v.instance());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (ScheduledEmailStretchyReportParamDateOption v : ScheduledEmailStretchyReportParamDateOption.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (ScheduledEmailStretchyReportParamDateOption v : ScheduledEmailStretchyReportParamDateOption.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getId")
    void test_getId() throws Exception {
        for (ScheduledEmailStretchyReportParamDateOption v : ScheduledEmailStretchyReportParamDateOption.values()) {
            assertNotNull(v.getId());
        }
    }
}