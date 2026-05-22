package org.apache.fineract.infrastructure.event.business.domain.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanDisbursalBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanDisbursalBusinessEvent obj = new LoanDisbursalBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}