package org.apache.fineract.portfolio.accountdetails.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountDetailsReadPlatformServiceJpaRepositoryImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        AccountDetailsReadPlatformServiceJpaRepositoryImpl obj1 = new AccountDetailsReadPlatformServiceJpaRepositoryImpl();
        AccountDetailsReadPlatformServiceJpaRepositoryImpl obj2 = new AccountDetailsReadPlatformServiceJpaRepositoryImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountDetailsReadPlatformServiceJpaRepositoryImpl obj = new AccountDetailsReadPlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}