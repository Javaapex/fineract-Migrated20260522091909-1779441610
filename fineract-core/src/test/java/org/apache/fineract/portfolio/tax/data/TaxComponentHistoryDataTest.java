package org.apache.fineract.portfolio.tax.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaxComponentHistoryDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TaxComponentHistoryData obj = new TaxComponentHistoryData(null, null, null);
        assertNotNull(obj);
    }
}