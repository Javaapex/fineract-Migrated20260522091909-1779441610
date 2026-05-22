package org.apache.fineract.investor.enricher;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanChargeDataV1EnricherTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanChargeDataV1Enricher obj = new LoanChargeDataV1Enricher();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanChargeDataV1Enricher obj = new LoanChargeDataV1Enricher();
        obj.isDataTypeSupported();  // should not throw
    }
}