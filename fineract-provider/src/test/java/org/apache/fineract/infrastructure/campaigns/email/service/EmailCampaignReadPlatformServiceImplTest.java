package org.apache.fineract.infrastructure.campaigns.email.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailCampaignReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        EmailCampaignReadPlatformServiceImpl obj = new EmailCampaignReadPlatformServiceImpl(null);
        assertNotNull(obj);
    }
}