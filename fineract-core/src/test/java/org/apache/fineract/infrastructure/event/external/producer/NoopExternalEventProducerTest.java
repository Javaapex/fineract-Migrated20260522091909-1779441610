package org.apache.fineract.infrastructure.event.external.producer;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NoopExternalEventProducerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        NoopExternalEventProducer obj = new NoopExternalEventProducer();
        assertNotNull(obj);
    }
}