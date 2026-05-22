package org.apache.fineract.infrastructure.event.external.repository.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalEventStatusTest {

    @Test
    @DisplayName("Test ExternalEventStatus enum values")
    void testValues() throws Exception {
        ExternalEventStatus[] vals = ExternalEventStatus.values();
        assertNotNull(vals);
        assertTrue(vals.length > 0);
        for (ExternalEventStatus v : vals) {
            assertEquals(v, ExternalEventStatus.valueOf(v.name()));
        }
    }
}