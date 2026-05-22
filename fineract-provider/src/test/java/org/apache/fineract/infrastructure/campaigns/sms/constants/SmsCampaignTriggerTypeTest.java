package org.apache.fineract.infrastructure.campaigns.sms.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsCampaignTriggerTypeTest {

    @Test
    @DisplayName("Test SmsCampaignTriggerType enum values")
    void testValues() throws Exception {
        SmsCampaignTriggerType[] vals = SmsCampaignTriggerType.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (SmsCampaignTriggerType v : vals) {
            assertEquals(v, SmsCampaignTriggerType.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (SmsCampaignTriggerType v : SmsCampaignTriggerType.values()) {
            assertNotNull(v.fromInt());
        }
    }

    @Test
    @DisplayName("Test triggerType")
    void test_triggerType() throws Exception {
        for (SmsCampaignTriggerType v : SmsCampaignTriggerType.values()) {
            assertNotNull(v.triggerType());
        }
    }

    @Test
    @DisplayName("Test triggerType")
    void test_triggerType() throws Exception {
        for (SmsCampaignTriggerType v : SmsCampaignTriggerType.values()) {
            assertNotNull(v.triggerType());
        }
    }
}