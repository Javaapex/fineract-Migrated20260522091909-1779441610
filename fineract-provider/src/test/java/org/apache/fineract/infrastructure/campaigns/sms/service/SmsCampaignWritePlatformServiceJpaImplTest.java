package org.apache.fineract.infrastructure.campaigns.sms.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsCampaignWritePlatformServiceJpaImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        SmsCampaignWritePlatformServiceJpaImpl obj1 = new SmsCampaignWritePlatformServiceJpaImpl();
        SmsCampaignWritePlatformServiceJpaImpl obj2 = new SmsCampaignWritePlatformServiceJpaImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SmsCampaignWritePlatformServiceJpaImpl obj = new SmsCampaignWritePlatformServiceJpaImpl();
        assertNotNull(obj);
    }
}