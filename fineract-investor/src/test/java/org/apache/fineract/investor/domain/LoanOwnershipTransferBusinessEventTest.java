package org.apache.fineract.investor.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOwnershipTransferBusinessEventTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanOwnershipTransferBusinessEvent obj = new LoanOwnershipTransferBusinessEvent(null, null);
        assertNotNull(obj);
        obj.getType();
    }
}