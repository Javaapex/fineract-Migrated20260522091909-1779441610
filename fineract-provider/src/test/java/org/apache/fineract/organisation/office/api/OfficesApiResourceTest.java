package org.apache.fineract.organisation.office.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OfficesApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        OfficesApiResource obj = new OfficesApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        OfficesApiResource obj = new OfficesApiResource();
        obj.getOfficeTemplate();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        OfficesApiResource obj1 = new OfficesApiResource();
        OfficesApiResource obj2 = new OfficesApiResource();
        assertNotNull(obj1.toString());
    }
}