package org.apache.fineract.infrastructure.campaigns.email.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PreviewCampaignMessageTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PreviewCampaignMessage obj = new PreviewCampaignMessage();
        assertNotNull(obj);
    }
}