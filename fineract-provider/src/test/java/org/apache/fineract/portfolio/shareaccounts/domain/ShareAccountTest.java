package org.apache.fineract.portfolio.shareaccounts.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ShareAccount obj = new ShareAccount();
        assertNotNull(obj);
        obj.setShareProduct(null);
        assertEquals(null, obj.getShareProduct());
        obj.setSubmittedDate(null);
        assertEquals(null, obj.getSubmittedDate());
        obj.setApprovedDate(null);
        assertEquals(null, obj.getApprovedDate());
        obj.setExternalId("test");
        obj.setSavingsAccount(null);
        obj.setPurchasedShares("test");
        obj.setAllowDividendCalculationForInactiveClients(true);
        obj.setLockPeriod("test");
        obj.setLockPeriodFrequencyEnum("test");
        obj.setminimumActivePeriod("test");
        obj.setminimumActivePeriodTypeEnum("test");
        obj.setCharges(new java.util.HashSet<>());
        assertEquals(new java.util.HashSet<>(), obj.getCharges());
        obj.setTotalPendingShares(null);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ShareAccount obj = new ShareAccount();
        obj.isAccountNumberRequiresAutoGeneration();  // should not throw
        obj.getClientId();  // should not throw
        obj.getClientName();  // should not throw
        obj.getClient();  // should not throw
        obj.getSavingsAccountNo();  // should not throw
        obj.getShareAccountTransactions();  // should not throw
        obj.getChargeTransactions();  // should not throw
        obj.getAccountNumber();  // should not throw
        obj.getPendingForApprovalSharePurchaseTransactions();  // should not throw
        obj.getCurrency();  // should not throw
        obj.getTotalApprovedShares();  // should not throw
        obj.getOfficeId();  // should not throw
        obj.getShareAccountTransaction();  // should not throw
        obj.getLockinPeriodFrequency();  // should not throw
        obj.getLockinPeriodFrequencyType();  // should not throw
        obj.getActivatedDate();  // should not throw
    }
}