package org.apache.fineract.infrastructure.springbatch.messagehandler.kafka;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class KafkaRemoteMessageListenerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        KafkaRemoteMessageListener obj = new KafkaRemoteMessageListener();
        assertNotNull(obj);
    }
}