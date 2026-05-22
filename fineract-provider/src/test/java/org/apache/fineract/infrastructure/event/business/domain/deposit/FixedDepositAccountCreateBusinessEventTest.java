package org.apache.fineract.infrastructure.event.business.domain.deposit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FixedDepositAccountCreateBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        FixedDepositAccountCreateBusinessEvent obj = new FixedDepositAccountCreateBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}