package org.apache.fineract.portfolio.loanproduct.productmix.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProductMixUpdateRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProductMixUpdateRequest obj = new ProductMixUpdateRequest();
        assertNotNull(obj);
    }
}