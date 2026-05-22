package org.apache.fineract.infrastructure.campaigns.jobs.sendmessagetosmsgateway;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SendMessageToSmsGatewayTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SendMessageToSmsGatewayTasklet obj = new SendMessageToSmsGatewayTasklet();
        assertNotNull(obj);
    }
}