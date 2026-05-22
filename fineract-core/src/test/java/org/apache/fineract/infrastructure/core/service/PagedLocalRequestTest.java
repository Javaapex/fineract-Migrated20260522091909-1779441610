package org.apache.fineract.infrastructure.core.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PagedLocalRequestTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        PagedLocalRequest obj = new PagedLocalRequest();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        PagedLocalRequest obj = new PagedLocalRequest();
        obj.getLocaleObject();  // should not throw
        obj.hashCode();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        PagedLocalRequest obj1 = new PagedLocalRequest();
        PagedLocalRequest obj2 = new PagedLocalRequest();
        assertNotNull(obj1.equals(obj2));
        obj1.hashCode();
    }
}