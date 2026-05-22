package org.apache.fineract.infrastructure.campaigns.sms.mapper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsCampaignMapperTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SmsCampaignMapper obj = new SmsCampaignMapper();
        assertNotNull(obj);
    }
}