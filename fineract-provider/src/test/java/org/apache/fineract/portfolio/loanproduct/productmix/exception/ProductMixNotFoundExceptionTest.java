package org.apache.fineract.portfolio.loanproduct.productmix.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProductMixNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ProductMixNotFoundException obj = new ProductMixNotFoundException(null);
        assertNotNull(obj);
    }
}