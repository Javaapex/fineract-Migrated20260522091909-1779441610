package org.apache.fineract.accounting.accrual.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingAccrualConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountingAccrualConfiguration obj = new AccountingAccrualConfiguration();
        assertNotNull(obj);
    }
}