package org.apache.fineract.accounting.rule.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingRuleApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountingRuleApiResource obj = new AccountingRuleApiResource();
        assertNotNull(obj);
    }
}