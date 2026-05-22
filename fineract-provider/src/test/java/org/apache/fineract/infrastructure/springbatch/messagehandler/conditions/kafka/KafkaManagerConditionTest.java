package org.apache.fineract.infrastructure.springbatch.messagehandler.conditions.kafka;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class KafkaManagerConditionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        KafkaManagerCondition obj = new KafkaManagerCondition();
        assertNotNull(obj);
    }
}