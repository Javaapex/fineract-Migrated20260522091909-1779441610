package org.apache.fineract.accounting.producttoaccountmapping.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProductToGLAccountMappingReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProductToGLAccountMappingReadPlatformServiceImpl obj = new ProductToGLAccountMappingReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}