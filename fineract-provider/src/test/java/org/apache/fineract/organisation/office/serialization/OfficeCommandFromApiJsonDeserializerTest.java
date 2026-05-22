package org.apache.fineract.organisation.office.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class OfficeCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        OfficeCommandFromApiJsonDeserializer obj = new OfficeCommandFromApiJsonDeserializer(null);
        assertNotNull(obj);
    }
}