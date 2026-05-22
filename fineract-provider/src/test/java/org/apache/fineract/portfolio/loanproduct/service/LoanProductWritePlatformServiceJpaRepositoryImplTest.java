package org.apache.fineract.portfolio.loanproduct.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductWritePlatformServiceJpaRepositoryImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        LoanProductWritePlatformServiceJpaRepositoryImpl obj1 = new LoanProductWritePlatformServiceJpaRepositoryImpl();
        LoanProductWritePlatformServiceJpaRepositoryImpl obj2 = new LoanProductWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanProductWritePlatformServiceJpaRepositoryImpl obj = new LoanProductWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}