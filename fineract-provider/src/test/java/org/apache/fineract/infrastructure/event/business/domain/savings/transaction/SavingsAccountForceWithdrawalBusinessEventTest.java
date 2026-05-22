package org.apache.fineract.infrastructure.event.business.domain.savings.transaction;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountForceWithdrawalBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsAccountForceWithdrawalBusinessEvent obj = new SavingsAccountForceWithdrawalBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}