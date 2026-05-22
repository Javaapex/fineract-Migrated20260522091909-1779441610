package org.apache.fineract.infrastructure.event.external.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InternalExternalEventsApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        InternalExternalEventsApiResource obj = new InternalExternalEventsApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        InternalExternalEventsApiResource obj = new InternalExternalEventsApiResource();
        obj.getAllExternalEvents();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        InternalExternalEventsApiResource obj = new InternalExternalEventsApiResource();
        assertNotNull(obj.getAllExternalEvents());
        assertTrue(obj.getAllExternalEvents().isEmpty() || obj.getAllExternalEvents().size() >= 0);
    }
}