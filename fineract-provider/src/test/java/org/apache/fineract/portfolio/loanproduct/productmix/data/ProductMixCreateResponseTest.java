package org.apache.fineract.portfolio.loanproduct.productmix.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProductMixCreateResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProductMixCreateResponse obj = new ProductMixCreateResponse();
        assertNotNull(obj);
    }
}