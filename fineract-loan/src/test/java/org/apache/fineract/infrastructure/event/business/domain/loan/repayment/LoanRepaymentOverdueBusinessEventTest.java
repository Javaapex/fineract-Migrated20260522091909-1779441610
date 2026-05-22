package org.apache.fineract.infrastructure.event.business.domain.loan.repayment;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanRepaymentOverdueBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanRepaymentOverdueBusinessEvent obj = new LoanRepaymentOverdueBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}