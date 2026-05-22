package org.apache.fineract.infrastructure.campaigns.sms.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CloseSmsCampaignCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CloseSmsCampaignCommandHandler obj = new CloseSmsCampaignCommandHandler();
        assertNotNull(obj);
    }
}