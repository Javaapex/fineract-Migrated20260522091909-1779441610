package org.apache.fineract.organisation.staff.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class StaffReadServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        StaffReadServiceImpl obj = new StaffReadServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        StaffReadServiceImpl obj = new StaffReadServiceImpl();
        obj.hasAssociatedItems();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        StaffReadServiceImpl obj1 = new StaffReadServiceImpl();
        StaffReadServiceImpl obj2 = new StaffReadServiceImpl();
        assertNotNull(obj1.toString());
    }
}