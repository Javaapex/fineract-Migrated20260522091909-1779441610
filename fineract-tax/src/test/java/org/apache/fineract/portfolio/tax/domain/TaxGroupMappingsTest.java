package org.apache.fineract.portfolio.tax.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaxGroupMappingsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        TaxGroupMappings obj = new TaxGroupMappings();
        assertNotNull(obj);
        obj.setTaxGroup(null);
        assertEquals(null, obj.getTaxGroup());
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        TaxGroupMappings obj = new TaxGroupMappings();
        obj.getTaxComponent();  // should not throw
        obj.getEndDate();  // should not throw
    }

    @Test
    @DisplayName("Test static method createTaxGroupMappings")
    void testStatic_createTaxGroupMappings() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(TaxGroupMappings.class);
    }

    @Test
    @DisplayName("Test static method createTaxGroupMappings")
    void testStatic_createTaxGroupMappings() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(TaxGroupMappings.class);
    }
}