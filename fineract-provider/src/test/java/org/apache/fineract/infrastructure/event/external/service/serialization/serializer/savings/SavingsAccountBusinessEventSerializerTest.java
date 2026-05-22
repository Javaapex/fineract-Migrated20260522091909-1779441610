package org.apache.fineract.infrastructure.event.external.service.serialization.serializer.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountBusinessEventSerializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SavingsAccountBusinessEventSerializer obj = new SavingsAccountBusinessEventSerializer();
        assertNotNull(obj);
    }
}