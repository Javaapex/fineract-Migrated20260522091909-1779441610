package org.apache.fineract.infrastructure.campaigns.sms.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateSmsCampaignCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateSmsCampaignCommandHandler obj = new UpdateSmsCampaignCommandHandler();
        assertNotNull(obj);
    }
}