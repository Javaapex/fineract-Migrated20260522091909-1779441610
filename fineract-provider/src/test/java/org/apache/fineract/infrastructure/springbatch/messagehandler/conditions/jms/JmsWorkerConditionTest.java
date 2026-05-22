package org.apache.fineract.infrastructure.springbatch.messagehandler.conditions.jms;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JmsWorkerConditionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JmsWorkerCondition obj = new JmsWorkerCondition();
        assertNotNull(obj);
    }
}