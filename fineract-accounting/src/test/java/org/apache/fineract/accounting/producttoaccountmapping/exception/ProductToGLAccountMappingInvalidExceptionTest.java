package org.apache.fineract.accounting.producttoaccountmapping.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProductToGLAccountMappingInvalidExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ProductToGLAccountMappingInvalidException obj = new ProductToGLAccountMappingInvalidException(null, null, null, null, null);
        assertNotNull(obj);
    }
}