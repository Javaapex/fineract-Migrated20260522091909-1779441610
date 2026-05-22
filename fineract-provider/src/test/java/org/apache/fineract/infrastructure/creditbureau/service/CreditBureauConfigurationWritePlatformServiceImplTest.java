package org.apache.fineract.infrastructure.creditbureau.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreditBureauConfigurationWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreditBureauConfigurationWritePlatformServiceImpl obj = new CreditBureauConfigurationWritePlatformServiceImpl(null, null, null, null);
        assertNotNull(obj);
    }
}