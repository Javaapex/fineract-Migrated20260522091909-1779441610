package org.apache.fineract.infrastructure.event.business.domain.loan.reaging;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanReAgeBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanReAgeBusinessEvent obj = new LoanReAgeBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}