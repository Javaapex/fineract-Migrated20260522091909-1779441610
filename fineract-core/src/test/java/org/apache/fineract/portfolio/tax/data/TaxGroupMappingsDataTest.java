package org.apache.fineract.portfolio.tax.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaxGroupMappingsDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TaxGroupMappingsData obj = new TaxGroupMappingsData();
        assertNotNull(obj);
    }
}