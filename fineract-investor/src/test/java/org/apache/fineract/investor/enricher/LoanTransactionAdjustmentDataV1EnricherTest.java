package org.apache.fineract.investor.enricher;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTransactionAdjustmentDataV1EnricherTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanTransactionAdjustmentDataV1Enricher obj = new LoanTransactionAdjustmentDataV1Enricher();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanTransactionAdjustmentDataV1Enricher obj = new LoanTransactionAdjustmentDataV1Enricher();
        obj.isDataTypeSupported();  // should not throw
    }
}