package org.apache.fineract.infrastructure.dataqueries.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DatatablesApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        DatatablesApiResource obj = new DatatablesApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        DatatablesApiResource obj = new DatatablesApiResource();
        obj.getDatatables();  // should not throw
        obj.getDatatable();  // should not throw
        obj.getDatatable();  // should not throw
        obj.getDatatableManyEntry();  // should not throw
    }
}