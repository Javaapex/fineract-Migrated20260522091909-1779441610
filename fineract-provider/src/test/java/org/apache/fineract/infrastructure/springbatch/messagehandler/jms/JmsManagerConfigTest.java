package org.apache.fineract.infrastructure.springbatch.messagehandler.jms;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JmsManagerConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JmsManagerConfig obj = new JmsManagerConfig();
        assertNotNull(obj);
    }
}