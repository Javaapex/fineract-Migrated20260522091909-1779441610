package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanChargePaidDetailTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanChargePaidDetail obj = new LoanChargePaidDetail(null, null, true);
        assertNotNull(obj);
        obj.getAmount();
        obj.getInstallment();
        obj.isFeeCharge();
    }
}