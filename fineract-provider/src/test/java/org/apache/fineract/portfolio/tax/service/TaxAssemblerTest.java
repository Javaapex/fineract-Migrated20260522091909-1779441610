package org.apache.fineract.portfolio.tax.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaxAssemblerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TaxAssembler obj = new TaxAssembler();
        assertNotNull(obj);
    }
}