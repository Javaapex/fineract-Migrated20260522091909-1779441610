package org.apache.fineract.infrastructure.campaigns.jobs.updatesmsoutboundwithcampaignmessage;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateSmsOutboundWithCampaignMessageTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateSmsOutboundWithCampaignMessageTasklet obj = new UpdateSmsOutboundWithCampaignMessageTasklet();
        assertNotNull(obj);
    }
}