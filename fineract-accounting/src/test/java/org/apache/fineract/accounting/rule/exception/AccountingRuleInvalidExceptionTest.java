package org.apache.fineract.accounting.rule.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingRuleInvalidExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AccountingRuleInvalidException obj = new AccountingRuleInvalidException(null, null);
        assertNotNull(obj);
    }
}