package org.apache.fineract.infrastructure.event.external.service.serialization.serializer.recurringdeposit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RecurringDepositAccountBusinessEventSerializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RecurringDepositAccountBusinessEventSerializer obj = new RecurringDepositAccountBusinessEventSerializer();
        assertNotNull(obj);
    }
}