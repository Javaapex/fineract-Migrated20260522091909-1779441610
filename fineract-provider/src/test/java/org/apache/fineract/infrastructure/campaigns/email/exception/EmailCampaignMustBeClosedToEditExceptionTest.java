package org.apache.fineract.infrastructure.campaigns.email.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EmailCampaignMustBeClosedToEditExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        EmailCampaignMustBeClosedToEditException obj = new EmailCampaignMustBeClosedToEditException(null);
        assertNotNull(obj);
    }
}