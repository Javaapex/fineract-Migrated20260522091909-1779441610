package org.apache.fineract.infrastructure.campaigns.email.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailCampaignStatusTest {

    @Test
    @DisplayName("Test EmailCampaignStatus enum values")
    void testValues() throws Exception {
        EmailCampaignStatus[] vals = EmailCampaignStatus.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (EmailCampaignStatus v : vals) {
            assertEquals(v, EmailCampaignStatus.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (EmailCampaignStatus v : EmailCampaignStatus.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (EmailCampaignStatus v : EmailCampaignStatus.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (EmailCampaignStatus v : EmailCampaignStatus.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test isActive")
    void test_isActive() throws Exception {
        for (EmailCampaignStatus v : EmailCampaignStatus.values()) {
            assertNotNull(v.isActive());
        }
    }

    @Test
    @DisplayName("Test isPending")
    void test_isPending() throws Exception {
        for (EmailCampaignStatus v : EmailCampaignStatus.values()) {
            assertNotNull(v.isPending());
        }
    }
}