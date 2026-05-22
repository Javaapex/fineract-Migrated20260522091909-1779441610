package org.apache.fineract.infrastructure.event.business.domain.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsPostInterestBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsPostInterestBusinessEvent obj = new SavingsPostInterestBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}