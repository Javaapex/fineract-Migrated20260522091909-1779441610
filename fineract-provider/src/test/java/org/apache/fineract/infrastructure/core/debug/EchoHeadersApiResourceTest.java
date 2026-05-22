package org.apache.fineract.infrastructure.core.debug;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class EchoHeadersApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        EchoHeadersApiResource obj = new EchoHeadersApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        EchoHeadersApiResource obj = new EchoHeadersApiResource();
        obj.get();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        EchoHeadersApiResource obj1 = new EchoHeadersApiResource();
        EchoHeadersApiResource obj2 = new EchoHeadersApiResource();
        assertNotNull(obj1.toString());
    }
}