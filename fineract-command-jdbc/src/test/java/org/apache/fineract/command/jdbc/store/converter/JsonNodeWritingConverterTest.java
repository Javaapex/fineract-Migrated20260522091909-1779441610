package org.apache.fineract.command.jdbc.store.converter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JsonNodeWritingConverterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JsonNodeWritingConverter obj = new JsonNodeWritingConverter();
        assertNotNull(obj);
    }
}