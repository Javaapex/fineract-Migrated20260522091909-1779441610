package org.apache.fineract.infrastructure.core.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CommandSerializerDefaultToJsonTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CommandSerializerDefaultToJson obj = new CommandSerializerDefaultToJson(null);
        assertNotNull(obj);
    }
}