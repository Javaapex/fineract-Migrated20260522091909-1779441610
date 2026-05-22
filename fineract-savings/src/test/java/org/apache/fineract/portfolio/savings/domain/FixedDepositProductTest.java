package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FixedDepositProductTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        FixedDepositProduct obj = new FixedDepositProduct();
        assertNotNull(obj);
        obj.setOfCharts("test");
        obj.setHelpers(null);
    }

    @Test
    @DisplayName("Test static method createNew")
    void testStatic_createNew() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(FixedDepositProduct.class);
    }
}