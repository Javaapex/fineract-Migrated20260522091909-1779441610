package org.apache.fineract.accounting.rule.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingRuleConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountingRuleConfiguration obj = new AccountingRuleConfiguration();
        assertNotNull(obj);
    }
}