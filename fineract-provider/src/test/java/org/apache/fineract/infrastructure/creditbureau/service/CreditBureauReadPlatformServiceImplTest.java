package org.apache.fineract.infrastructure.creditbureau.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreditBureauReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        CreditBureauReadPlatformServiceImpl obj = new CreditBureauReadPlatformServiceImpl(null, null);
        assertNotNull(obj);
    }
}