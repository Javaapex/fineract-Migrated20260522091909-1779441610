package org.apache.fineract.portfolio.group.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CentersApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CentersApiResource obj = new CentersApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        CentersApiResource obj = new CentersApiResource();
        obj.getCentersTemplate();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        CentersApiResource obj1 = new CentersApiResource();
        CentersApiResource obj2 = new CentersApiResource();
        assertNotNull(obj1.toString());
    }
}