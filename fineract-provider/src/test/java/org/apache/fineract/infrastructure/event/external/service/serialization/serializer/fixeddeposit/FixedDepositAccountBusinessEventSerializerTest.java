package org.apache.fineract.infrastructure.event.external.service.serialization.serializer.fixeddeposit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FixedDepositAccountBusinessEventSerializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FixedDepositAccountBusinessEventSerializer obj = new FixedDepositAccountBusinessEventSerializer();
        assertNotNull(obj);
    }
}