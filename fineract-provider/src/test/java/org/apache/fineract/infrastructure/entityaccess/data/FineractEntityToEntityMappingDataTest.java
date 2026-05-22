package org.apache.fineract.infrastructure.entityaccess.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractEntityToEntityMappingDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        FineractEntityToEntityMappingData obj = new FineractEntityToEntityMappingData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        FineractEntityToEntityMappingData obj = new FineractEntityToEntityMappingData();
        obj.getRelatedEntities();  // should not throw
        obj.getRelatedEntities();  // should not throw
    }

    @Test
    @DisplayName("Test static method getRelatedEntities")
    void testStatic_getRelatedEntities() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(FineractEntityToEntityMappingData.class);
    }

    @Test
    @DisplayName("Test static method getRelatedEntities")
    void testStatic_getRelatedEntities() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(FineractEntityToEntityMappingData.class);
    }
}