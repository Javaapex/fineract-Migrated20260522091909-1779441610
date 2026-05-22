package org.apache.fineract.infrastructure.event.external.jobs;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PurgeExternalEventsConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PurgeExternalEventsConfig obj = new PurgeExternalEventsConfig();
        assertNotNull(obj);
    }
}