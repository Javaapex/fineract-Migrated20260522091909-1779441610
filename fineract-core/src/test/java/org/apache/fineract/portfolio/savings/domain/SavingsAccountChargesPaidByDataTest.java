package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountChargesPaidByDataTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsAccountChargesPaidByData obj = new SavingsAccountChargesPaidByData(null, null);
        assertNotNull(obj);
        obj.isFeeCharge();
        obj.isPenaltyCharge();
    }
}