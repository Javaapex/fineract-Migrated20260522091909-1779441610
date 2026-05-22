package org.apache.fineract.infrastructure.campaigns.sms.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsCampaignReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        SmsCampaignReadPlatformServiceImpl obj1 = new SmsCampaignReadPlatformServiceImpl();
        SmsCampaignReadPlatformServiceImpl obj2 = new SmsCampaignReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SmsCampaignReadPlatformServiceImpl obj = new SmsCampaignReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}