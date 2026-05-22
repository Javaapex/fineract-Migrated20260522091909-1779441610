package org.apache.fineract.organisation.monetary.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MoneyDeserializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MoneyDeserializer obj = new MoneyDeserializer();
        assertNotNull(obj);
    }
}