package org.apache.fineract.infrastructure.event.business.domain.savings.transaction;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsWithdrawalBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsWithdrawalBusinessEvent obj = new SavingsWithdrawalBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}