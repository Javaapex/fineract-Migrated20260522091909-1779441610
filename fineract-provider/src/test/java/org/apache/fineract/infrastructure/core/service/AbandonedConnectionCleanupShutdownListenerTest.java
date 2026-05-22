package org.apache.fineract.infrastructure.core.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AbandonedConnectionCleanupShutdownListenerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AbandonedConnectionCleanupShutdownListener obj = new AbandonedConnectionCleanupShutdownListener();
        assertNotNull(obj);
    }
}