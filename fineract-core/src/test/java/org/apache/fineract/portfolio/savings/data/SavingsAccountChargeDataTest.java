package org.apache.fineract.portfolio.savings.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountChargeDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsAccountChargeData obj = new SavingsAccountChargeData(1L, java.math.BigDecimal.ONE, null);
        assertNotNull(obj);
        obj.isFeeCharge();
        obj.isWithdrawalFee();
        obj.isAnnualFee();
        obj.isSavingsActivation();
    }
}