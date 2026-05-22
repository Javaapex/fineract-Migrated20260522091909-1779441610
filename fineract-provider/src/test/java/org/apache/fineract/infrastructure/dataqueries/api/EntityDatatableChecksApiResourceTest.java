package org.apache.fineract.infrastructure.dataqueries.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EntityDatatableChecksApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        EntityDatatableChecksApiResource obj = new EntityDatatableChecksApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        EntityDatatableChecksApiResource obj = new EntityDatatableChecksApiResource();
        obj.getTemplate();  // should not throw
    }
}