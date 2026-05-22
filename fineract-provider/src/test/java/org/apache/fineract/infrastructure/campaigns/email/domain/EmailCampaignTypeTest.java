package org.apache.fineract.infrastructure.campaigns.email.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailCampaignTypeTest {

    @Test
    @DisplayName("Test EmailCampaignType enum values")
    void testValues() throws Exception {
        EmailCampaignType[] vals = EmailCampaignType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (EmailCampaignType v : vals) {
            assertEquals(v, EmailCampaignType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (EmailCampaignType v : EmailCampaignType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (EmailCampaignType v : EmailCampaignType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (EmailCampaignType v : EmailCampaignType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test isDirect")
    void test_isDirect() throws Exception {
        for (EmailCampaignType v : EmailCampaignType.values()) {
            assertNotNull(v.isDirect());
        }
    }

    @Test
    @DisplayName("Test isSchedule")
    void test_isSchedule() throws Exception {
        for (EmailCampaignType v : EmailCampaignType.values()) {
            assertNotNull(v.isSchedule());
        }
    }
}