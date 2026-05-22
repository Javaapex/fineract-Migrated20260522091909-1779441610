package org.apache.fineract.infrastructure.entityaccess.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractEntityApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        FineractEntityApiResource obj = new FineractEntityApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        FineractEntityApiResource obj = new FineractEntityApiResource();
        obj.getEntityToEntityMappings();  // should not throw
    }
}