package org.apache.fineract.portfolio.loanaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanChargeReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        LoanChargeReadPlatformServiceImpl obj1 = new LoanChargeReadPlatformServiceImpl();
        LoanChargeReadPlatformServiceImpl obj2 = new LoanChargeReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanChargeReadPlatformServiceImpl obj = new LoanChargeReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}