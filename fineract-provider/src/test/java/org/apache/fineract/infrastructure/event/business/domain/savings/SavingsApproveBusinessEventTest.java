package org.apache.fineract.infrastructure.event.business.domain.savings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsApproveBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        SavingsApproveBusinessEvent obj = new SavingsApproveBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}