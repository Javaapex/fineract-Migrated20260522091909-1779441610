package org.apache.fineract.infrastructure.event.external.jobs;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SendAsynchronousEventsConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SendAsynchronousEventsConfig obj = new SendAsynchronousEventsConfig();
        assertNotNull(obj);
    }
}