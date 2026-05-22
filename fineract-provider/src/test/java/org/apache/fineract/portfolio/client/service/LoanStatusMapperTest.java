package org.apache.fineract.portfolio.client.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanStatusMapperTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanStatusMapper obj = new LoanStatusMapper(null);
        assertNotNull(obj);
        obj.isPendingApproval();
        obj.isAwaitingDisbursal();
        obj.isOpen();
        obj.isWithdrawnByClient();
        obj.isRejected();
        obj.isClosed();
        obj.isOverpaid();
    }
}