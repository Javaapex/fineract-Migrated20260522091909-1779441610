package org.apache.fineract.infrastructure.event.business.domain.loan.reamortization;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanReAmortizeBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanReAmortizeBusinessEvent obj = new LoanReAmortizeBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}