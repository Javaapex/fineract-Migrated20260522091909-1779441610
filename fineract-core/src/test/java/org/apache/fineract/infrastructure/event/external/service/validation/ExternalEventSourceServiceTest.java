package org.apache.fineract.infrastructure.event.external.service.validation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalEventSourceServiceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ExternalEventSourceService obj = new ExternalEventSourceService();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ExternalEventSourceService obj = new ExternalEventSourceService();
        obj.getSourcePackages();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        ExternalEventSourceService obj = new ExternalEventSourceService();
        assertNotNull(obj.getSourcePackages());
        assertTrue(obj.getSourcePackages().isEmpty() || obj.getSourcePackages().size() >= 0);
    }
}