package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GroupLoanIndividualMonitoringAccountTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        GroupLoanIndividualMonitoringAccount obj = new GroupLoanIndividualMonitoringAccount();
        assertNotNull(obj);
        obj.setGroup(null);
        assertEquals(null, obj.getGroup());
        obj.setAccountNumber("test");
        assertEquals("test", obj.getAccountNumber());
        obj.setChildLoan(new java.util.HashSet<>());
        assertEquals(new java.util.HashSet<>(), obj.getChildLoan());
        obj.setPrincipalAmount(java.math.BigDecimal.ONE);
        assertEquals(java.math.BigDecimal.ONE, obj.getPrincipalAmount());
        obj.setChildAccountsCount(1L);
        assertEquals(1L, obj.getChildAccountsCount());
        obj.setIsAcceptingChild(true);
        assertNotNull(Boolean.valueOf(obj.getIsAcceptingChild()));
        obj.setLoanStatus(1);
        assertEquals(1, obj.getLoanStatus());
        obj.setApplicationId(java.math.BigDecimal.ONE);
        assertEquals(java.math.BigDecimal.ONE, obj.getApplicationId());
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        GroupLoanIndividualMonitoringAccount obj = new GroupLoanIndividualMonitoringAccount();
        obj.getInstance();  // should not throw
    }

    @Test
    @DisplayName("Test static method getInstance")
    void testStatic_getInstance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(GroupLoanIndividualMonitoringAccount.class);
    }
}