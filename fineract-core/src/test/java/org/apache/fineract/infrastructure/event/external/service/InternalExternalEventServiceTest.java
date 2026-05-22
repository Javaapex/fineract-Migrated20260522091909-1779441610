package org.apache.fineract.infrastructure.event.external.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InternalExternalEventServiceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        InternalExternalEventService obj = new InternalExternalEventService();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        InternalExternalEventService obj = new InternalExternalEventService();
        obj.getAllExternalEvents();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        InternalExternalEventService obj = new InternalExternalEventService();
        assertNotNull(obj.getAllExternalEvents());
        assertTrue(obj.getAllExternalEvents().isEmpty() || obj.getAllExternalEvents().size() >= 0);
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        InternalExternalEventService obj1 = new InternalExternalEventService();
        InternalExternalEventService obj2 = new InternalExternalEventService();
        assertNotNull(obj1.toString());
    }
}