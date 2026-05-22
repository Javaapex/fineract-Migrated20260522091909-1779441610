package org.apache.fineract.accounting.rule.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingTagRuleDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountingTagRuleData obj = new AccountingTagRuleData();
        assertNotNull(obj);
    }
}