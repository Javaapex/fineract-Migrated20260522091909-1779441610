package org.apache.fineract.accounting.common;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingDropdownReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccountingDropdownReadPlatformServiceImpl obj = new AccountingDropdownReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}