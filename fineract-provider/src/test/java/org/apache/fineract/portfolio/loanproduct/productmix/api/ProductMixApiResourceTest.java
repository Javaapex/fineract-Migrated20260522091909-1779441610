package org.apache.fineract.portfolio.loanproduct.productmix.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProductMixApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProductMixApiResource obj = new ProductMixApiResource();
        assertNotNull(obj);
    }
}