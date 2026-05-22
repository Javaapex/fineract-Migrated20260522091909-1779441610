package org.apache.fineract.infrastructure.campaigns.sms.constants;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsCampaignStatusTest {

    @Test
    @DisplayName("Test SmsCampaignStatus enum values")
    void testValues() throws Exception {
        SmsCampaignStatus[] vals = SmsCampaignStatus.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (SmsCampaignStatus v : vals) {
            assertEquals(v, SmsCampaignStatus.valueOf(v.name()));
        }
    }

    @Test
    @DisplayName("Test fromInt")
    void test_fromInt() throws Exception {
        for (SmsCampaignStatus v : SmsCampaignStatus.values()) {
            assertNotNull(v.fromInt());
        }
    }
}