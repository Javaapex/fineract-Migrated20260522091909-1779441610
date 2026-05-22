package org.apache.fineract.portfolio.loanproduct.productmix.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProductMixDeleteCommandTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProductMixDeleteCommand obj = new ProductMixDeleteCommand();
        assertNotNull(obj);
    }
}