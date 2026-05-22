package org.apache.fineract.infrastructure.event.business.domain.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanStatusChangedBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanStatusChangedBusinessEvent obj = new LoanStatusChangedBusinessEvent(null, null);
        assertNotNull(obj);
        obj.getType();
        obj.getOldStatus();
    }
}