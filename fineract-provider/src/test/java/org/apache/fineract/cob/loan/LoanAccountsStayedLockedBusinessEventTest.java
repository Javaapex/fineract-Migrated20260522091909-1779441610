package org.apache.fineract.cob.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanAccountsStayedLockedBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanAccountsStayedLockedBusinessEvent obj = new LoanAccountsStayedLockedBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
        obj.getCategory();
        obj.getAggregateRootId();
    }
}