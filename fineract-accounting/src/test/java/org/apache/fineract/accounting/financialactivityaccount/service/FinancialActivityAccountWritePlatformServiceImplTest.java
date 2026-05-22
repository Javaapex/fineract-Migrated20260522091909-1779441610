package org.apache.fineract.accounting.financialactivityaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FinancialActivityAccountWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FinancialActivityAccountWritePlatformServiceImpl obj = new FinancialActivityAccountWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}