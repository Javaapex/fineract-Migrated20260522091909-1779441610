package org.apache.fineract.accounting.rule.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingRuleRepositoryWrapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        AccountingRuleRepositoryWrapper obj = new AccountingRuleRepositoryWrapper(null);
        assertNotNull(obj);
    }
}