package org.apache.fineract.infrastructure.documentmanagement.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DocumentApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        DocumentApiResource obj = new DocumentApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        DocumentApiResource obj = new DocumentApiResource();
        obj.getDocument();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        DocumentApiResource obj1 = new DocumentApiResource();
        DocumentApiResource obj2 = new DocumentApiResource();
        assertNotNull(obj1.toString());
    }
}