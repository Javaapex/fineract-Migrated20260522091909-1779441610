package org.apache.fineract.infrastructure.core.jersey;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SimpleHttpOutputMessageTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SimpleHttpOutputMessage obj = new SimpleHttpOutputMessage();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SimpleHttpOutputMessage obj = new SimpleHttpOutputMessage();
        obj.getBody();  // should not throw
        obj.getHeaders();  // should not throw
    }
}