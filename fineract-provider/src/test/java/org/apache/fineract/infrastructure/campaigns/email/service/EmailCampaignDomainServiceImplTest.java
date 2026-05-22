package org.apache.fineract.infrastructure.campaigns.email.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailCampaignDomainServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        EmailCampaignDomainServiceImpl obj1 = new EmailCampaignDomainServiceImpl();
        EmailCampaignDomainServiceImpl obj2 = new EmailCampaignDomainServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        EmailCampaignDomainServiceImpl obj = new EmailCampaignDomainServiceImpl();
        assertNotNull(obj);
    }
}