package org.apache.fineract.accounting.rule.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingRuleDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountingRuleData obj = new AccountingRuleData();
        assertNotNull(obj);
    }
}