package org.apache.fineract.portfolio.tax.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaxDetailsDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TaxDetailsData obj = new TaxDetailsData();
        assertNotNull(obj);
    }
}