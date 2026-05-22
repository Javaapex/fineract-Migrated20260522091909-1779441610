package org.apache.fineract.portfolio.tax.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaxConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TaxConfiguration obj = new TaxConfiguration();
        assertNotNull(obj);
    }
}