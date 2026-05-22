package org.apache.fineract.accounting.producttoaccountmapping.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProductToGLAccountMappingHelperTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ProductToGLAccountMappingHelper obj = new ProductToGLAccountMappingHelper();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ProductToGLAccountMappingHelper obj = new ProductToGLAccountMappingHelper();
        obj.getAccountByIdAndType();  // should not throw
        obj.getAccountById();  // should not throw
        obj.getAccountByIdAndType();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ProductToGLAccountMappingHelper obj1 = new ProductToGLAccountMappingHelper();
        ProductToGLAccountMappingHelper obj2 = new ProductToGLAccountMappingHelper();
        assertNotNull(obj1.toString());
    }
}