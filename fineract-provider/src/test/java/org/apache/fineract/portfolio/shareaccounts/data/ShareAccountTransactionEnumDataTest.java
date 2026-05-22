package org.apache.fineract.portfolio.shareaccounts.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountTransactionEnumDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        ShareAccountTransactionEnumData obj = new ShareAccountTransactionEnumData(null, null, null);
        assertNotNull(obj);
        obj.getId();
        obj.getCode();
        obj.getValue();
        obj.isApplied();
        obj.isApproved();
        obj.isRejected();
        obj.isPurchased();
        obj.isRedeemed();
        obj.isChargePayment();
    }
}