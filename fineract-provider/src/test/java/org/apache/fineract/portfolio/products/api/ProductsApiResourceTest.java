package org.apache.fineract.portfolio.products.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProductsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProductsApiResource obj = new ProductsApiResource();
        assertNotNull(obj);
    }
}