package org.apache.fineract.infrastructure.creditbureau.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreditBureauConfigurationCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreditBureauConfigurationCommandFromApiJsonDeserializer obj = new CreditBureauConfigurationCommandFromApiJsonDeserializer(null);
        assertNotNull(obj);
    }
}