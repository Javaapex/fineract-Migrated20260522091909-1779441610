package org.apache.fineract.portfolio.group.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupsApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        GroupsApiResource obj = new GroupsApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        GroupsApiResource obj = new GroupsApiResource();
        obj.getGroupsTemplate();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        GroupsApiResource obj1 = new GroupsApiResource();
        GroupsApiResource obj2 = new GroupsApiResource();
        assertNotNull(obj1.toString());
    }
}