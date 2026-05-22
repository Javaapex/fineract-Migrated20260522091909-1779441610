package org.apache.fineract.infrastructure.campaigns.sms.data.dto;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsCampaignPreviewDtoTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SmsCampaignPreviewDto obj = new SmsCampaignPreviewDto();
        assertNotNull(obj);
    }
}