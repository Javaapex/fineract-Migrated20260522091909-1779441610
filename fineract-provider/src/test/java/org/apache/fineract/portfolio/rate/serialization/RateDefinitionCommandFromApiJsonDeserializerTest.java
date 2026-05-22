package org.apache.fineract.portfolio.rate.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RateDefinitionCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        RateDefinitionCommandFromApiJsonDeserializer obj = new RateDefinitionCommandFromApiJsonDeserializer(null);
        assertNotNull(obj);
    }
}