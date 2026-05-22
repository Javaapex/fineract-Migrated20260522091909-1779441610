package org.apache.fineract.portfolio.savings.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsApplicationProcessWritePlatformServiceJpaRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SavingsApplicationProcessWritePlatformServiceJpaRepositoryImpl obj = new SavingsApplicationProcessWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}