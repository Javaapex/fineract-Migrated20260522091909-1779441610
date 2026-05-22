package org.apache.fineract.accounting.accrual.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccrualAccountingWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AccrualAccountingWritePlatformServiceImpl obj = new AccrualAccountingWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}