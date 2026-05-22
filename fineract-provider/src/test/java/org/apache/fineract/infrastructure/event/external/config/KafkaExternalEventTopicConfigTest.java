package org.apache.fineract.infrastructure.event.external.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class KafkaExternalEventTopicConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        KafkaExternalEventTopicConfig obj = new KafkaExternalEventTopicConfig();
        assertNotNull(obj);
    }
}