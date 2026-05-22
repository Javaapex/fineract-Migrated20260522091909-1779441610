package org.apache.fineract.organisation.monetary.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CurrencyWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CurrencyWritePlatformServiceJpaRepositoryImpl obj = new CurrencyWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}