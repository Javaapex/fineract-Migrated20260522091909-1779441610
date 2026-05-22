package org.apache.fineract.portfolio.loanproduct.productmix.handler;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProductMixUpdateCommandHandlerTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProductMixUpdateCommandHandler obj = new ProductMixUpdateCommandHandler();
        assertNotNull(obj);
    }
}