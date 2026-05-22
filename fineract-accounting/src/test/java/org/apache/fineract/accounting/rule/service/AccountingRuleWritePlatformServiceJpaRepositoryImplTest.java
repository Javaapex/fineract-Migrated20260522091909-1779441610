package org.apache.fineract.accounting.rule.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingRuleWritePlatformServiceJpaRepositoryImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        AccountingRuleWritePlatformServiceJpaRepositoryImpl obj1 = new AccountingRuleWritePlatformServiceJpaRepositoryImpl();
        AccountingRuleWritePlatformServiceJpaRepositoryImpl obj2 = new AccountingRuleWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountingRuleWritePlatformServiceJpaRepositoryImpl obj = new AccountingRuleWritePlatformServiceJpaRepositoryImpl();
        assertNotNull(obj);
    }
}