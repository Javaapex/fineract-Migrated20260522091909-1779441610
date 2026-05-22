package org.apache.fineract.infrastructure.campaigns.sms.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsCampaignDropdownReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SmsCampaignDropdownReadPlatformServiceImpl obj = new SmsCampaignDropdownReadPlatformServiceImpl(null);
        assertNotNull(obj);
    }
}