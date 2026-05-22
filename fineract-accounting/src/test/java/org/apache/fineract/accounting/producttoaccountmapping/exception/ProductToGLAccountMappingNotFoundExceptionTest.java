package org.apache.fineract.accounting.producttoaccountmapping.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProductToGLAccountMappingNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ProductToGLAccountMappingNotFoundException obj = new ProductToGLAccountMappingNotFoundException(null, null, null);
        assertNotNull(obj);
    }
}