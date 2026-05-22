package org.apache.fineract.infrastructure.campaigns.sms.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsCampaignNotFoundTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SmsCampaignNotFound obj = new SmsCampaignNotFound(null);
        assertNotNull(obj);
    }
}