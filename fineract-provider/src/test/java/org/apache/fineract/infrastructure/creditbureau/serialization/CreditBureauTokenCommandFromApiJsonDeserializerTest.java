package org.apache.fineract.infrastructure.creditbureau.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreditBureauTokenCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreditBureauTokenCommandFromApiJsonDeserializer obj = new CreditBureauTokenCommandFromApiJsonDeserializer(null);
        assertNotNull(obj);
    }
}