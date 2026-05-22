package org.apache.fineract.accounting.glaccount.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GLAccountCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GLAccountCommandFromApiJsonDeserializer obj = new GLAccountCommandFromApiJsonDeserializer();
        assertNotNull(obj);
    }
}