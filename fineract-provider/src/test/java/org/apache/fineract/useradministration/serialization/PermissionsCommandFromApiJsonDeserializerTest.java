package org.apache.fineract.useradministration.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PermissionsCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        PermissionsCommandFromApiJsonDeserializer obj = new PermissionsCommandFromApiJsonDeserializer(null);
        assertNotNull(obj);
    }
}