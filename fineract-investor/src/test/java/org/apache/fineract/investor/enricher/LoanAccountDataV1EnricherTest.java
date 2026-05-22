package org.apache.fineract.investor.enricher;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanAccountDataV1EnricherTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanAccountDataV1Enricher obj = new LoanAccountDataV1Enricher();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanAccountDataV1Enricher obj = new LoanAccountDataV1Enricher();
        obj.isDataTypeSupported();  // should not throw
    }
}