package org.apache.fineract.accounting.rule.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingRuleNotFoundExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AccountingRuleNotFoundException obj = new AccountingRuleNotFoundException(null);
        assertNotNull(obj);
    }
}