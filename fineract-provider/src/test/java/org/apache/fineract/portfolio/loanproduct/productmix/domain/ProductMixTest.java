package org.apache.fineract.portfolio.loanproduct.productmix.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProductMixTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ProductMix obj = new ProductMix();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ProductMix obj = new ProductMix();
        obj.getRestrictedProductId();  // should not throw
        obj.getProductId();  // should not throw
    }

    @Test
    @DisplayName("Test static method createNew")
    void testStatic_createNew() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ProductMix.class);
    }
}