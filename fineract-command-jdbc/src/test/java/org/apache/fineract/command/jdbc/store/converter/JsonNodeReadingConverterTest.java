package org.apache.fineract.command.jdbc.store.converter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class JsonNodeReadingConverterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        JsonNodeReadingConverter obj = new JsonNodeReadingConverter();
        assertNotNull(obj);
    }
}