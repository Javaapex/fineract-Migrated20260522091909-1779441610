package org.apache.fineract.infrastructure.event.external.service.serialization.serializer.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanDelinquencyRangeChangeBusinessEventSerializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanDelinquencyRangeChangeBusinessEventSerializer obj = new LoanDelinquencyRangeChangeBusinessEventSerializer();
        assertNotNull(obj);
    }
}