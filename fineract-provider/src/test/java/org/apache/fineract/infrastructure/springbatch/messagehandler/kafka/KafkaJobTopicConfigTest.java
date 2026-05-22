package org.apache.fineract.infrastructure.springbatch.messagehandler.kafka;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class KafkaJobTopicConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        KafkaJobTopicConfig obj = new KafkaJobTopicConfig();
        assertNotNull(obj);
    }
}