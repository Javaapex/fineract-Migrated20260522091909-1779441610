package org.apache.fineract.infrastructure.security.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TwoFactorServiceImplTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        TwoFactorServiceImpl obj = new TwoFactorServiceImpl(null, null, null, null, null, null, null);
        assertNotNull(obj);
        obj.getDeliveryMethodsForUser();
    }
}