package org.apache.fineract.infrastructure.core.jersey.serializer;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JacksonLocalDateBeanSerializerModifierTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JacksonLocalDateBeanSerializerModifier obj = new JacksonLocalDateBeanSerializerModifier();
        assertNotNull(obj);
    }
}