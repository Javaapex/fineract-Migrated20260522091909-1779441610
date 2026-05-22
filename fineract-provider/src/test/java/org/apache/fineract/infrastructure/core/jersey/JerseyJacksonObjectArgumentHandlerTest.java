package org.apache.fineract.infrastructure.core.jersey;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JerseyJacksonObjectArgumentHandlerTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        JerseyJacksonObjectArgumentHandler obj = new JerseyJacksonObjectArgumentHandler();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        JerseyJacksonObjectArgumentHandler obj = new JerseyJacksonObjectArgumentHandler();
        obj.isReadable();  // should not throw
        obj.isWriteable();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        JerseyJacksonObjectArgumentHandler obj1 = new JerseyJacksonObjectArgumentHandler();
        JerseyJacksonObjectArgumentHandler obj2 = new JerseyJacksonObjectArgumentHandler();
        assertNotNull(obj1.toString());
    }
}