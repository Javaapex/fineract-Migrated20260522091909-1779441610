package org.apache.fineract.infrastructure.event.business.domain.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanApplyOverdueChargeBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanApplyOverdueChargeBusinessEvent obj = new LoanApplyOverdueChargeBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}