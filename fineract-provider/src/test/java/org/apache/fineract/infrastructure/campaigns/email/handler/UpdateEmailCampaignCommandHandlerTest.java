package org.apache.fineract.infrastructure.campaigns.email.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateEmailCampaignCommandHandlerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        UpdateEmailCampaignCommandHandler obj = new UpdateEmailCampaignCommandHandler(null);
        assertNotNull(obj);
    }
}