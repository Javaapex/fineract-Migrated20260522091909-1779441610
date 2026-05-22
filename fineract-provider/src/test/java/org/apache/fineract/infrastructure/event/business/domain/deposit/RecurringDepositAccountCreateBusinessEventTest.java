package org.apache.fineract.infrastructure.event.business.domain.deposit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RecurringDepositAccountCreateBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        RecurringDepositAccountCreateBusinessEvent obj = new RecurringDepositAccountCreateBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}