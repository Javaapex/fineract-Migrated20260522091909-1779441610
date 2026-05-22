package org.apache.fineract.infrastructure.campaigns.sms.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsCampaignTimeLineTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SmsCampaignTimeLine obj = new SmsCampaignTimeLine();
        assertNotNull(obj);
    }
}