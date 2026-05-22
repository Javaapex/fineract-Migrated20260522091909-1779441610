package org.apache.fineract.infrastructure.campaigns.sms.data.dto;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsCampaignUpdateDtoTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SmsCampaignUpdateDto obj = new SmsCampaignUpdateDto();
        assertNotNull(obj);
    }
}