package org.apache.fineract.accounting.rule.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingRuleDataExceptionTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AccountingRuleDataException obj = new AccountingRuleDataException(null, null);
        assertNotNull(obj);
    }
}