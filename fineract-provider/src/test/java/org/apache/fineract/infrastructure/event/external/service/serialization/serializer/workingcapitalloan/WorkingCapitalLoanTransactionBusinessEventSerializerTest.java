package org.apache.fineract.infrastructure.event.external.service.serialization.serializer.workingcapitalloan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanTransactionBusinessEventSerializerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalLoanTransactionBusinessEventSerializer obj = new WorkingCapitalLoanTransactionBusinessEventSerializer();
        assertNotNull(obj);
    }
}