package org.apache.fineract.cob.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountsStayedLockedBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsAccountsStayedLockedBusinessEvent obj = new SavingsAccountsStayedLockedBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
        obj.getCategory();
        obj.getAggregateRootId();
    }
}