package org.apache.fineract.accounting.rule.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingRuleDuplicateExceptionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountingRuleDuplicateException obj = new AccountingRuleDuplicateException();
        assertNotNull(obj);
    }
}