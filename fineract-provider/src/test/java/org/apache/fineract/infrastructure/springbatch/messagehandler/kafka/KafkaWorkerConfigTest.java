package org.apache.fineract.infrastructure.springbatch.messagehandler.kafka;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class KafkaWorkerConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        KafkaWorkerConfig obj = new KafkaWorkerConfig();
        assertNotNull(obj);
    }
}