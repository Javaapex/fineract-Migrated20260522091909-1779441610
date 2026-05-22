package org.apache.fineract.accounting.closure.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLClosureCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GLClosureCommandFromApiJsonDeserializer obj = new GLClosureCommandFromApiJsonDeserializer();
        assertNotNull(obj);
    }
}