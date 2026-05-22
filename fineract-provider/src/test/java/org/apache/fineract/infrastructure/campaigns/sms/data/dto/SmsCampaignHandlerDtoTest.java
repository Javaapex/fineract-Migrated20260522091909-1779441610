package org.apache.fineract.infrastructure.campaigns.sms.data.dto;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsCampaignHandlerDtoTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(SmsCampaignHandlerDto.class);
        assertNotNull(SmsCampaignHandlerDto.ACTIVATE_COMMAND);
        assertNotNull(SmsCampaignHandlerDto.CLOSE_COMMAND);
        assertNotNull(SmsCampaignHandlerDto.REACTIVATE_COMMAND);
        assertNotNull(SmsCampaignHandlerDto.serialVersionUID);
    }
}