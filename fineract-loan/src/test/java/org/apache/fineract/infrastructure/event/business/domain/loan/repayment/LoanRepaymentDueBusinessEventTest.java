package org.apache.fineract.infrastructure.event.business.domain.loan.repayment;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanRepaymentDueBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanRepaymentDueBusinessEvent obj = new LoanRepaymentDueBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}