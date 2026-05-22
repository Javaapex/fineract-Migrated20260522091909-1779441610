package org.apache.fineract.portfolio.products.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProductNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ProductNotFoundException obj = new ProductNotFoundException(null, "test");
        assertNotNull(obj);
    }
}