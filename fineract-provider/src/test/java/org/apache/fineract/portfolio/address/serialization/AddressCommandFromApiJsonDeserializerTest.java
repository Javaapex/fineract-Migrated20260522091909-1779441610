package org.apache.fineract.portfolio.address.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AddressCommandFromApiJsonDeserializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AddressCommandFromApiJsonDeserializer obj = new AddressCommandFromApiJsonDeserializer();
        assertNotNull(obj);
    }
}