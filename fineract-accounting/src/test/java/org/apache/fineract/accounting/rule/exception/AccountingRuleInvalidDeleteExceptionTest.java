package org.apache.fineract.accounting.rule.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingRuleInvalidDeleteExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AccountingRuleInvalidDeleteException obj = new AccountingRuleInvalidDeleteException(null, null, null);
        assertNotNull(obj);
    }
}