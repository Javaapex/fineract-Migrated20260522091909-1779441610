package org.apache.fineract.infrastructure.campaigns.jobs.updatesmsoutboundwithcampaignmessage;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateSmsOutboundWithCampaignMessageConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateSmsOutboundWithCampaignMessageConfig obj = new UpdateSmsOutboundWithCampaignMessageConfig();
        assertNotNull(obj);
    }
}