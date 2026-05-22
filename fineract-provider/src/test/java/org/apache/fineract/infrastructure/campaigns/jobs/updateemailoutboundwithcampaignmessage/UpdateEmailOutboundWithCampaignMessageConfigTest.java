package org.apache.fineract.infrastructure.campaigns.jobs.updateemailoutboundwithcampaignmessage;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateEmailOutboundWithCampaignMessageConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateEmailOutboundWithCampaignMessageConfig obj = new UpdateEmailOutboundWithCampaignMessageConfig();
        assertNotNull(obj);
    }
}