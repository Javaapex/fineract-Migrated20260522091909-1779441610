package org.apache.fineract.organisation.monetary.serialization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MoneySerializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MoneySerializer obj = new MoneySerializer();
        assertNotNull(obj);
    }
}