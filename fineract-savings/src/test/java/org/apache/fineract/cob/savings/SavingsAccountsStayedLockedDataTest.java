package org.apache.fineract.cob.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountsStayedLockedDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SavingsAccountsStayedLockedData obj = new SavingsAccountsStayedLockedData();
        assertNotNull(obj);
    }
}