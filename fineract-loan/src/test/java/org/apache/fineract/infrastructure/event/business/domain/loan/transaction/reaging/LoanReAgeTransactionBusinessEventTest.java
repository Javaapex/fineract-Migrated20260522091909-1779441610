package org.apache.fineract.infrastructure.event.business.domain.loan.transaction.reaging;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanReAgeTransactionBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanReAgeTransactionBusinessEvent obj = new LoanReAgeTransactionBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}