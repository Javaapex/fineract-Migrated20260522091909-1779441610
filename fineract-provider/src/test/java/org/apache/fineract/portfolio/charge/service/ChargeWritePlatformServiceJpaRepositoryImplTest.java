package org.apache.fineract.portfolio.charge.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargeWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ChargeWritePlatformServiceJpaRepositoryImpl obj = new ChargeWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}