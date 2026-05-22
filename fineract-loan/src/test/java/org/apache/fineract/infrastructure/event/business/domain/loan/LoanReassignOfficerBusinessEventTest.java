package org.apache.fineract.infrastructure.event.business.domain.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanReassignOfficerBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanReassignOfficerBusinessEvent obj = new LoanReassignOfficerBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}