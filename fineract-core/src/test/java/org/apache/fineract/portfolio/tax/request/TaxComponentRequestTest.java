package org.apache.fineract.portfolio.tax.request;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaxComponentRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TaxComponentRequest obj = new TaxComponentRequest();
        assertNotNull(obj);
    }
}