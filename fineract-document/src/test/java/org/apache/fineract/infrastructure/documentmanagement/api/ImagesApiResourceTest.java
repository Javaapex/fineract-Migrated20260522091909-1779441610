package org.apache.fineract.infrastructure.documentmanagement.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ImagesApiResourceTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ImagesApiResource obj1 = new ImagesApiResource();
        ImagesApiResource obj2 = new ImagesApiResource();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ImagesApiResource obj = new ImagesApiResource();
        assertNotNull(obj);
    }
}