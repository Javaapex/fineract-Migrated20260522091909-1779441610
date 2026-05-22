package org.apache.fineract.accounting.productaccountmapping.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProductToGLAccountMappingWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProductToGLAccountMappingWritePlatformServiceImpl obj = new ProductToGLAccountMappingWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}