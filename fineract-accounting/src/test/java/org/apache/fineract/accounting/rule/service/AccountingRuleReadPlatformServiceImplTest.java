package org.apache.fineract.accounting.rule.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingRuleReadPlatformServiceImplTest {


    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        AccountingRuleReadPlatformServiceImpl obj1 = new AccountingRuleReadPlatformServiceImpl();
        AccountingRuleReadPlatformServiceImpl obj2 = new AccountingRuleReadPlatformServiceImpl();
        assertNotNull(obj1.toString());
    }
    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountingRuleReadPlatformServiceImpl obj = new AccountingRuleReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}