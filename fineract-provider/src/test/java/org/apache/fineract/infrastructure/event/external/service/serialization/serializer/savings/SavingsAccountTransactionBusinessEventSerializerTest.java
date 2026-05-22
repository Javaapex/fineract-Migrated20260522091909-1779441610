package org.apache.fineract.infrastructure.event.external.service.serialization.serializer.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountTransactionBusinessEventSerializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SavingsAccountTransactionBusinessEventSerializer obj = new SavingsAccountTransactionBusinessEventSerializer();
        assertNotNull(obj);
    }
}