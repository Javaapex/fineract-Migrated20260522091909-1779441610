package org.apache.fineract.infrastructure.event.business.domain.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsCreateBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsCreateBusinessEvent obj = new SavingsCreateBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}