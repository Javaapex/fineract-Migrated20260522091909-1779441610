package org.apache.fineract.infrastructure.core.jersey.converter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JsonConverterTest {

    @Test
    @DisplayName("Test interface exists")
    void testInterfaceExists() throws Exception {
        assertNotNull(JsonConverter.class);
    }
}