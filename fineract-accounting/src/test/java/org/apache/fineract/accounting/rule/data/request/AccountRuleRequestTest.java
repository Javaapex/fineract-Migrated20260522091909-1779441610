package org.apache.fineract.accounting.rule.data.request;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountRuleRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountRuleRequest obj = new AccountRuleRequest();
        assertNotNull(obj);
    }
}