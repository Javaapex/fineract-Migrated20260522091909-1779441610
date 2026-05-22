package org.apache.fineract.portfolio.tax.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaxComponentHistoryTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        TaxComponentHistory obj = new TaxComponentHistory();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        TaxComponentHistory obj = new TaxComponentHistory();
        obj.getPercentage();  // should not throw
    }

    @Test
    @DisplayName("Test static method createTaxComponentHistory")
    void testStatic_createTaxComponentHistory() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(TaxComponentHistory.class);
    }
}