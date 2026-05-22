package org.apache.fineract.accounting.jobs.accountrunningbalanceupdate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountRunningBalanceUpdateConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountRunningBalanceUpdateConfig obj = new AccountRunningBalanceUpdateConfig();
        assertNotNull(obj);
    }
}