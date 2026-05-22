package org.apache.fineract.infrastructure.event.business.domain.loan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanInitiateTransferBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanInitiateTransferBusinessEvent obj = new LoanInitiateTransferBusinessEvent(null);
        assertNotNull(obj);
        obj.getType();
    }
}