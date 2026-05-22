package org.apache.fineract.infrastructure.campaigns.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CampaignTypeTest {

    @Test
    @DisplayName("Test CampaignType enum values")
    void testValues() throws Exception {
        CampaignType[] vals = CampaignType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (CampaignType v : vals) {
            assertEquals(v, CampaignType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test getValue")
    void test_getValue() throws Exception {
        for (CampaignType v : CampaignType.values()) {
            assertNotNull(v.getValue());
        }
    }

    @Test
    @DisplayName("Test getCode")
    void test_getCode() throws Exception {
        for (CampaignType v : CampaignType.values()) {
            assertNotNull(v.getCode());
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (CampaignType v : CampaignType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test campaignType")
    void test_campaignType() throws Exception {
        for (CampaignType v : CampaignType.values()) {
            assertNotNull(v.campaignType());
        }
    }

    @Test
    @DisplayName("Test campaignType")
    void test_campaignType() throws Exception {
        for (CampaignType v : CampaignType.values()) {
            assertNotNull(v.campaignType());
        }
    }
}