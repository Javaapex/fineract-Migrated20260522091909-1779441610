package org.apache.fineract.infrastructure.campaigns.sms.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsCampaignApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SmsCampaignApiResource obj = new SmsCampaignApiResource();
        assertNotNull(obj);
    }
}