package org.apache.fineract.infrastructure.core.jersey;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JerseyConfigTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        JerseyConfig obj = new JerseyConfig();
        assertNotNull(obj);
        obj.setup("test");
    }
}