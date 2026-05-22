package org.apache.fineract.infrastructure.core.messaging.jms;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ActiveMQMessageFactoryTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ActiveMQMessageFactory obj = new ActiveMQMessageFactory();
        assertNotNull(obj);
    }
}