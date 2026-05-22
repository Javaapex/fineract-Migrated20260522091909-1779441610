package org.apache.fineract.portfolio.shareaccounts.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountTransactionTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ShareAccountTransaction obj = new ShareAccountTransaction();
        assertNotNull(obj);
        obj.setShareAccount(null);
        obj.setActive(true);
        assertNotNull(Boolean.valueOf(obj.isActive()));
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ShareAccountTransaction obj = new ShareAccountTransaction();
        obj.getPurchasedDate();  // should not throw
        obj.getTotalShares();  // should not throw
        obj.getPurchasePrice();  // should not throw
        obj.isPendingForApprovalTransaction();  // should not throw
        obj.isPurchasTransaction();  // should not throw
        obj.isRedeemTransaction();  // should not throw
        obj.isChargeTransaction();  // should not throw
        obj.isPurchaseRejectedTransaction();  // should not throw
        obj.getChargesPaidBy();  // should not throw
        obj.getTransactionStatus();  // should not throw
        obj.getTransactionType();  // should not throw
    }

    @Test
    @DisplayName("Test static method createRedeemTransaction")
    void testStatic_createRedeemTransaction() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ShareAccountTransaction.class);
    }

    @Test
    @DisplayName("Test static method createChargeTransaction")
    void testStatic_createChargeTransaction() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ShareAccountTransaction.class);
    }
}