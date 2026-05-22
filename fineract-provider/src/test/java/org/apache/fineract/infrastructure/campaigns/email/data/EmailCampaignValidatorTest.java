package org.apache.fineract.infrastructure.campaigns.email.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailCampaignValidatorTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        EmailCampaignValidator obj = new EmailCampaignValidator(null);
        assertNotNull(obj);
    }
}