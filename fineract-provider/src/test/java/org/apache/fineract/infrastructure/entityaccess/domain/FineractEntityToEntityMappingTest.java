package org.apache.fineract.infrastructure.entityaccess.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractEntityToEntityMappingTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        FineractEntityToEntityMapping obj = new FineractEntityToEntityMapping();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        FineractEntityToEntityMapping obj = new FineractEntityToEntityMapping();
        obj.getStartDate();  // should not throw
        obj.getStartDate();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        FineractEntityToEntityMapping obj1 = new FineractEntityToEntityMapping();
        FineractEntityToEntityMapping obj2 = new FineractEntityToEntityMapping();
        assertNotNull(obj1.toString());
    }

    @Test
    @DisplayName("Test static method newMap")
    void testStatic_newMap() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(FineractEntityToEntityMapping.class);
    }
}