package org.apache.fineract.infrastructure.campaigns.sms.data.dto;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsCampaignParamReqTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SmsCampaignParamReq obj = new SmsCampaignParamReq();
        assertNotNull(obj);
    }
}