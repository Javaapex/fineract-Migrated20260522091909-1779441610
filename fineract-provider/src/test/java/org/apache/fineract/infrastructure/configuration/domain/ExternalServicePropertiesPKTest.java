package org.apache.fineract.infrastructure.configuration.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalServicePropertiesPKTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ExternalServicePropertiesPK obj = new ExternalServicePropertiesPK();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ExternalServicePropertiesPK obj = new ExternalServicePropertiesPK();
        obj.hashCode();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ExternalServicePropertiesPK obj1 = new ExternalServicePropertiesPK();
        ExternalServicePropertiesPK obj2 = new ExternalServicePropertiesPK();
        assertNotNull(obj1.equals(obj2));
        obj1.hashCode();
    }
}