package org.apache.fineract.infrastructure.campaigns.sms.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SmsCampaignMustBeClosedToEditExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SmsCampaignMustBeClosedToEditException obj = new SmsCampaignMustBeClosedToEditException(null);
        assertNotNull(obj);
    }
}