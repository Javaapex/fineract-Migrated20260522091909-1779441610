package org.apache.fineract.infrastructure.event.external.service.serialization.serializer.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanInstallmentLevelDelinquencyEventProducerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanInstallmentLevelDelinquencyEventProducer obj = new LoanInstallmentLevelDelinquencyEventProducer();
        assertNotNull(obj);
    }
}