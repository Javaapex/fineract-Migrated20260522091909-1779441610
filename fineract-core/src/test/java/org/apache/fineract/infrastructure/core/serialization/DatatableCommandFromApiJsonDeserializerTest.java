package org.apache.fineract.infrastructure.core.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DatatableCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        DatatableCommandFromApiJsonDeserializer obj = new DatatableCommandFromApiJsonDeserializer(null, null);
        assertNotNull(obj);
    }
}