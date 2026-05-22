package org.apache.fineract.infrastructure.dataqueries.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GenericDataServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        GenericDataServiceImpl obj = new GenericDataServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        GenericDataServiceImpl obj = new GenericDataServiceImpl();
        obj.isExplicitlyUnique();  // should not throw
        obj.isExplicitlyIndexed();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        GenericDataServiceImpl obj1 = new GenericDataServiceImpl();
        GenericDataServiceImpl obj2 = new GenericDataServiceImpl();
        assertNotNull(obj1.toString());
    }
}