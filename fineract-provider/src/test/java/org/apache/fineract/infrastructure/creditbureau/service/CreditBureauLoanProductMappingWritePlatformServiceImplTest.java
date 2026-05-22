package org.apache.fineract.infrastructure.creditbureau.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreditBureauLoanProductMappingWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreditBureauLoanProductMappingWritePlatformServiceImpl obj = new CreditBureauLoanProductMappingWritePlatformServiceImpl(null, null, null, null, null);
        assertNotNull(obj);
    }
}