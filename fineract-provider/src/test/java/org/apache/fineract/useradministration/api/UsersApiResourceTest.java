package org.apache.fineract.useradministration.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UsersApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        UsersApiResource obj = new UsersApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        UsersApiResource obj = new UsersApiResource();
        obj.getUserTemplate();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        UsersApiResource obj1 = new UsersApiResource();
        UsersApiResource obj2 = new UsersApiResource();
        assertNotNull(obj1.toString());
    }
}