package org.apache.fineract.infrastructure.event.business.domain.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanAccountDelinquencyPauseChangedBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanAccountDelinquencyPauseChangedBusinessEvent obj = new LoanAccountDelinquencyPauseChangedBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}