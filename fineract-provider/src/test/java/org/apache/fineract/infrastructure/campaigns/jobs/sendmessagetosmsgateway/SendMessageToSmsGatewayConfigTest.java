package org.apache.fineract.infrastructure.campaigns.jobs.sendmessagetosmsgateway;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SendMessageToSmsGatewayConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SendMessageToSmsGatewayConfig obj = new SendMessageToSmsGatewayConfig();
        assertNotNull(obj);
    }
}