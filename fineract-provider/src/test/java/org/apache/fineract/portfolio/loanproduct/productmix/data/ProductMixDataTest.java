package org.apache.fineract.portfolio.loanproduct.productmix.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProductMixDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProductMixData obj = new ProductMixData();
        assertNotNull(obj);
    }
}