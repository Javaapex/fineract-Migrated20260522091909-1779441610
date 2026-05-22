package org.apache.fineract.infrastructure.codes.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CodeValueCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CodeValueCommandFromApiJsonDeserializer obj = new CodeValueCommandFromApiJsonDeserializer(null);
        assertNotNull(obj);
    }
}