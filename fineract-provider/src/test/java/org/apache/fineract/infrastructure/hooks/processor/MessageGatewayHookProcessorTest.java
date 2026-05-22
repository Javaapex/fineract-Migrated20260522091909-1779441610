package org.apache.fineract.infrastructure.hooks.processor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MessageGatewayHookProcessorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MessageGatewayHookProcessor obj = new MessageGatewayHookProcessor();
        assertNotNull(obj);
    }
}