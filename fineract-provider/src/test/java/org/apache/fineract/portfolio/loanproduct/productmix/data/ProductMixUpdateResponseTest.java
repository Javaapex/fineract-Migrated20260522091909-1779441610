package org.apache.fineract.portfolio.loanproduct.productmix.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProductMixUpdateResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProductMixUpdateResponse obj = new ProductMixUpdateResponse();
        assertNotNull(obj);
    }
}