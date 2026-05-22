package org.apache.fineract.portfolio.tax.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaxComponentApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TaxComponentApiResource obj = new TaxComponentApiResource();
        assertNotNull(obj);
    }
}