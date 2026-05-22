package org.apache.fineract.infrastructure.campaigns.email.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailCampaignApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        EmailCampaignApiResource obj = new EmailCampaignApiResource();
        assertNotNull(obj);
    }
}