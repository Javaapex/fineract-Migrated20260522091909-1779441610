package org.apache.fineract.infrastructure.event.business.domain.loan.transaction;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTransactionFlagsDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanTransactionFlagsData obj = new LoanTransactionFlagsData();
        assertNotNull(obj);
    }
}