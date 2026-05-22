package org.apache.fineract.infrastructure.event.business.domain.loan.charge;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanWaiveChargeBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanWaiveChargeBusinessEvent obj = new LoanWaiveChargeBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}