package org.apache.fineract.infrastructure.event.business.domain.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanDelinquencyRangeChangeBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanDelinquencyRangeChangeBusinessEvent obj = new LoanDelinquencyRangeChangeBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}