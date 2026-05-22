package org.apache.fineract.infrastructure.event.external.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EventTaskExecutorConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        EventTaskExecutorConfig obj = new EventTaskExecutorConfig();
        assertNotNull(obj);
    }
}