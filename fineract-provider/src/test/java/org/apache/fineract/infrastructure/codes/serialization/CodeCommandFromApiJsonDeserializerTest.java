package org.apache.fineract.infrastructure.codes.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CodeCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CodeCommandFromApiJsonDeserializer obj = new CodeCommandFromApiJsonDeserializer(null);
        assertNotNull(obj);
    }
}