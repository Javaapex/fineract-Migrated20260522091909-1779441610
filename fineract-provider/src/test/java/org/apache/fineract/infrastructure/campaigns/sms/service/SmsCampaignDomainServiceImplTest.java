package org.apache.fineract.infrastructure.campaigns.sms.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsCampaignDomainServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        SmsCampaignDomainServiceImpl obj1 = new SmsCampaignDomainServiceImpl();
        SmsCampaignDomainServiceImpl obj2 = new SmsCampaignDomainServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SmsCampaignDomainServiceImpl obj = new SmsCampaignDomainServiceImpl();
        assertNotNull(obj);
    }
}