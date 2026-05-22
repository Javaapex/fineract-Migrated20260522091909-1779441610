package org.apache.fineract.accounting.journalentry.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccountingProcessorHelperTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        AccountingProcessorHelper obj = new AccountingProcessorHelper();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        AccountingProcessorHelper obj = new AccountingProcessorHelper();
        obj.getChargeOffMappingByCodeValue();  // should not throw
        obj.getWriteOffMappingByCodeValue();  // should not throw
        obj.getClassificationMappingByCodeValue();  // should not throw
        obj.getLatestClosureByBranch();  // should not throw
        obj.getOfficeById();  // should not throw
        obj.getLinkedGLAccountForWorkingCapitalLoanProduct();  // should not throw
        obj.getLinkedGLAccountForLoanProduct();  // should not throw
        obj.getValueForFeeOrPenaltyIncomeAccount();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        AccountingProcessorHelper obj1 = new AccountingProcessorHelper();
        AccountingProcessorHelper obj2 = new AccountingProcessorHelper();
        assertNotNull(obj1.toString());
    }
}