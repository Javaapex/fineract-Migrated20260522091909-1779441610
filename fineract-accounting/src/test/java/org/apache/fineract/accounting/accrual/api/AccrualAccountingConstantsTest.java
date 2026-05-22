package org.apache.fineract.accounting.accrual.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccrualAccountingConstantsTest {

    @Test
    @DisplayName("Test constants exist")
    void testConstantsExist() throws Exception {
        assertNotNull(AccrualAccountingConstants.class);
        assertNotNull(AccrualAccountingConstants.ACCRUE_TILL_PARAM_NAME);
        assertNotNull(AccrualAccountingConstants.LOCALE_PARAM_NAME);
        assertNotNull(AccrualAccountingConstants.DATE_FORMAT_PARAM_NAME);
        assertNotNull(AccrualAccountingConstants.PERIODIC_ACCRUAL_ACCOUNTING_RESOURCE_NAME);
        assertNotNull(AccrualAccountingConstants.PERIODIC_ACCRUAL_ACCOUNTING_EXECUTION_ERROR_CODE);
    }
}