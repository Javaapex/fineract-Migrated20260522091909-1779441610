package org.apache.fineract.infrastructure.campaigns.email.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailCampaignNotFoundTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        EmailCampaignNotFound obj = new EmailCampaignNotFound(null);
        assertNotNull(obj);
    }
}