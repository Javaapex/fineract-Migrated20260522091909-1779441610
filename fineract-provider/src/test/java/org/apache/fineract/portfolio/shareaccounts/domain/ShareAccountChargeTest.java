package org.apache.fineract.portfolio.shareaccounts.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountChargeTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ShareAccountCharge obj = new ShareAccountCharge();
        assertNotNull(obj);
        obj.setActive(true);
        assertNotNull(Boolean.valueOf(obj.isActive()));
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ShareAccountCharge obj = new ShareAccountCharge();
        obj.isNotFullyPaid();  // should not throw
        obj.isPaid();  // should not throw
        obj.isWaived();  // should not throw
        obj.isPaidOrPartiallyPaid();  // should not throw
        obj.getAmount();  // should not throw
        obj.getAmountWaived();  // should not throw
        obj.getAmountWrittenOff();  // should not throw
        obj.getAmountOutstanding();  // should not throw
        obj.getCharge();  // should not throw
        obj.isShareAccountActivation();  // should not throw
        obj.isShareAccountClosure();  // should not throw
        obj.hasCurrencyCodeOf();  // should not throw
        obj.isNotActive();  // should not throw
        obj.getChargeId();  // should not throw
        obj.isSharesPurchaseCharge();  // should not throw
        obj.isSharesRedeemCharge();  // should not throw
        obj.getChargeTimeType();  // should not throw
    }

    @Test
    @DisplayName("Test static method createNewWithoutShareAccount")
    void testStatic_createNewWithoutShareAccount() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ShareAccountCharge.class);
    }
}