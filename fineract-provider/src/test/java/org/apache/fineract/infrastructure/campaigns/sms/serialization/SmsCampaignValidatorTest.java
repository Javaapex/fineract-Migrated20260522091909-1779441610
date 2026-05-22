package org.apache.fineract.infrastructure.campaigns.sms.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsCampaignValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SmsCampaignValidator obj = new SmsCampaignValidator(null);
        assertNotNull(obj);
        obj.isValidNotificationOrSms();
    }
}