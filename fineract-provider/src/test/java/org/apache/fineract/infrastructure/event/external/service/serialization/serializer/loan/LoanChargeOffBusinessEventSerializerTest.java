package org.apache.fineract.infrastructure.event.external.service.serialization.serializer.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanChargeOffBusinessEventSerializerTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanChargeOffBusinessEventSerializer obj = new LoanChargeOffBusinessEventSerializer(null, null, null, null, null, new java.util.ArrayList<>());
        assertNotNull(obj);
    }
}