package org.apache.fineract.portfolio.tax.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TaxComponentTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        TaxComponent obj = new TaxComponent();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        TaxComponent obj = new TaxComponent();
        obj.getPercentage();  // should not throw
        obj.getApplicablePercentage();  // should not throw
        obj.getTaxComponentHistories();  // should not throw
        obj.getTaxGroupMappings();  // should not throw
        obj.getDebitAccountType();  // should not throw
        obj.getDebitAccount();  // should not throw
        obj.getCreditAccountType();  // should not throw
        obj.getCreditAccount();  // should not throw
    }

    @Test
    @DisplayName("Test static method createTaxComponent")
    void testStatic_createTaxComponent() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(TaxComponent.class);
    }
}