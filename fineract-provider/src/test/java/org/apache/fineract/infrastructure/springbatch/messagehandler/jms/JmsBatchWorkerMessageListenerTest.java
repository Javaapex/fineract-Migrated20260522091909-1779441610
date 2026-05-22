package org.apache.fineract.infrastructure.springbatch.messagehandler.jms;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JmsBatchWorkerMessageListenerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JmsBatchWorkerMessageListener obj = new JmsBatchWorkerMessageListener();
        assertNotNull(obj);
    }
}