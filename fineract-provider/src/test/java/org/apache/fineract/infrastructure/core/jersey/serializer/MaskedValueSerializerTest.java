package org.apache.fineract.infrastructure.core.jersey.serializer;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MaskedValueSerializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MaskedValueSerializer obj = new MaskedValueSerializer();
        assertNotNull(obj);
    }
}