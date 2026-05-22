package org.apache.fineract.portfolio.tax.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaxGroupApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TaxGroupApiResource obj = new TaxGroupApiResource();
        assertNotNull(obj);
    }
}