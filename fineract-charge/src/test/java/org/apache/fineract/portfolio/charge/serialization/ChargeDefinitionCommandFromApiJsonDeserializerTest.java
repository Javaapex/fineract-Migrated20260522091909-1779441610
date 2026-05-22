package org.apache.fineract.portfolio.charge.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargeDefinitionCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ChargeDefinitionCommandFromApiJsonDeserializer obj = new ChargeDefinitionCommandFromApiJsonDeserializer(null);
        assertNotNull(obj);
    }
}