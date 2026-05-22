package org.apache.fineract.infrastructure.event.external.producer;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class NoopExternalEventEnabledTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        NoopExternalEventEnabled obj = new NoopExternalEventEnabled();
        assertNotNull(obj);
    }
}