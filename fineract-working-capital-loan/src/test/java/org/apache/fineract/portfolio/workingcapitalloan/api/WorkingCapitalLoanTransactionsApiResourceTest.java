package org.apache.fineract.portfolio.workingcapitalloan.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanTransactionsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        WorkingCapitalLoanTransactionsApiResource obj = new WorkingCapitalLoanTransactionsApiResource();
        assertNotNull(obj);
    }
}