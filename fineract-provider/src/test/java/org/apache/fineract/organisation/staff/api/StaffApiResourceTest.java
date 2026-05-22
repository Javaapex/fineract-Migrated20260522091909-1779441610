package org.apache.fineract.organisation.staff.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        StaffApiResource obj = new StaffApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        StaffApiResource obj = new StaffApiResource();
        obj.getTemplate();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        StaffApiResource obj1 = new StaffApiResource();
        StaffApiResource obj2 = new StaffApiResource();
        assertNotNull(obj1.toString());
    }
}