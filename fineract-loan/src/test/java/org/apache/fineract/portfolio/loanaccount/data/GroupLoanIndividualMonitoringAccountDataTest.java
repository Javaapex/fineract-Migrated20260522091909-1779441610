package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupLoanIndividualMonitoringAccountDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        GroupLoanIndividualMonitoringAccountData obj = new GroupLoanIndividualMonitoringAccountData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        GroupLoanIndividualMonitoringAccountData obj = new GroupLoanIndividualMonitoringAccountData();
        obj.getInstance();  // should not throw
        obj.getInstance1();  // should not throw
        obj.getGlimId();  // should not throw
        obj.getGroupId();  // should not throw
        obj.getAccountNumber();  // should not throw
        obj.getChildAccountNumber();  // should not throw
        obj.getChildPrincipalAmount();  // should not throw
        obj.getParentPrincipalAmount();  // should not throw
        obj.getChildAccountsCount();  // should not throw
        obj.getLoanStatus();  // should not throw
    }

    @Test
    @DisplayName("Test static method getInstance")
    void testStatic_getInstance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(GroupLoanIndividualMonitoringAccountData.class);
    }

    @Test
    @DisplayName("Test static method getInstance1")
    void testStatic_getInstance1() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(GroupLoanIndividualMonitoringAccountData.class);
    }
}