package org.apache.fineract.infrastructure.springbatch.messagehandler.jms;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JmsWorkerConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JmsWorkerConfig obj = new JmsWorkerConfig();
        assertNotNull(obj);
    }
}