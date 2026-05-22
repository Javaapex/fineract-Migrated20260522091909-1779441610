package org.apache.fineract.infrastructure.event.external.service.serialization.serializer.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanChargeDeletedBusinessEventSerializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanChargeDeletedBusinessEventSerializer obj = new LoanChargeDeletedBusinessEventSerializer();
        assertNotNull(obj);
    }
}