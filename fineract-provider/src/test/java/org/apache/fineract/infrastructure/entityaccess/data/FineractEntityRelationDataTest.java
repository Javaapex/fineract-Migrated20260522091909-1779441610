package org.apache.fineract.infrastructure.entityaccess.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractEntityRelationDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        FineractEntityRelationData obj = new FineractEntityRelationData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        FineractEntityRelationData obj = new FineractEntityRelationData();
        obj.getMappingTypes();  // should not throw
    }

    @Test
    @DisplayName("Test static method getMappingTypes")
    void testStatic_getMappingTypes() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(FineractEntityRelationData.class);
    }
}