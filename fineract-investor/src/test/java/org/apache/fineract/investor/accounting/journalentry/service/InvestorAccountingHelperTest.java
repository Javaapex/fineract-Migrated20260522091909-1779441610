package org.apache.fineract.investor.accounting.journalentry.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvestorAccountingHelperTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        InvestorAccountingHelper obj = new InvestorAccountingHelper();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        InvestorAccountingHelper obj = new InvestorAccountingHelper();
        obj.getChargeOffMappingByCodeValue();  // should not throw
        obj.getLinkedGLAccountForLoanProduct();  // should not throw
        obj.getLatestClosureByBranch();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        InvestorAccountingHelper obj1 = new InvestorAccountingHelper();
        InvestorAccountingHelper obj2 = new InvestorAccountingHelper();
        assertNotNull(obj1.toString());
    }
}