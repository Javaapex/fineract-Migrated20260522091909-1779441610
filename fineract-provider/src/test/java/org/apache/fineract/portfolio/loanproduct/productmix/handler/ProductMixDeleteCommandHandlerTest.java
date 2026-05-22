package org.apache.fineract.portfolio.loanproduct.productmix.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProductMixDeleteCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProductMixDeleteCommandHandler obj = new ProductMixDeleteCommandHandler();
        assertNotNull(obj);
    }
}