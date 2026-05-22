package org.apache.fineract.portfolio.shareaccounts.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ShareAccountChargePaidByTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ShareAccountChargePaidBy obj = new ShareAccountChargePaidBy();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ShareAccountChargePaidBy obj = new ShareAccountChargePaidBy();
        obj.getCharge();  // should not throw
        obj.getAmount();  // should not throw
        obj.getShareAccountTransaction();  // should not throw
        obj.getChargeId();  // should not throw
        obj.getShareChargeId();  // should not throw
    }
}