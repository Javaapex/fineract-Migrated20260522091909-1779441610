package org.apache.fineract.infrastructure.core.jersey.serializer;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JacksonDeserializerAdapterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JacksonDeserializerAdapter obj = new JacksonDeserializerAdapter();
        assertNotNull(obj);
    }
}