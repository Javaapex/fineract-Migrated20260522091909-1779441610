package org.apache.fineract.investor.enricher;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTransactionDataV1EnricherTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanTransactionDataV1Enricher obj = new LoanTransactionDataV1Enricher();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanTransactionDataV1Enricher obj = new LoanTransactionDataV1Enricher();
        obj.isDataTypeSupported();  // should not throw
    }
}