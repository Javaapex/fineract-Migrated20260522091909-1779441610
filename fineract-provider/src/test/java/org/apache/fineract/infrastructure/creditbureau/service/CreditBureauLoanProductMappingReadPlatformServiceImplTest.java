package org.apache.fineract.infrastructure.creditbureau.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreditBureauLoanProductMappingReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreditBureauLoanProductMappingReadPlatformServiceImpl obj = new CreditBureauLoanProductMappingReadPlatformServiceImpl(null, null);
        assertNotNull(obj);
    }
}