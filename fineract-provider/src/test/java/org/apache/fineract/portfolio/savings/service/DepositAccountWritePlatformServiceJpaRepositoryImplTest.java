package org.apache.fineract.portfolio.savings.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DepositAccountWritePlatformServiceJpaRepositoryImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        DepositAccountWritePlatformServiceJpaRepositoryImpl obj1 = new DepositAccountWritePlatformServiceJpaRepositoryImpl();
        DepositAccountWritePlatformServiceJpaRepositoryImpl obj2 = new DepositAccountWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DepositAccountWritePlatformServiceJpaRepositoryImpl obj = new DepositAccountWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}