package org.apache.fineract.infrastructure.creditbureau.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreditBureauCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreditBureauCommandFromApiJsonDeserializer obj = new CreditBureauCommandFromApiJsonDeserializer(null);
        assertNotNull(obj);
    }
}