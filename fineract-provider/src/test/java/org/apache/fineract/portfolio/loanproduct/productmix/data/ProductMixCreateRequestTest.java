package org.apache.fineract.portfolio.loanproduct.productmix.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProductMixCreateRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProductMixCreateRequest obj = new ProductMixCreateRequest();
        assertNotNull(obj);
    }
}