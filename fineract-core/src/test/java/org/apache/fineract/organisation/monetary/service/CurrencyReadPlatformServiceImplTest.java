package org.apache.fineract.organisation.monetary.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CurrencyReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CurrencyReadPlatformServiceImpl obj = new CurrencyReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}