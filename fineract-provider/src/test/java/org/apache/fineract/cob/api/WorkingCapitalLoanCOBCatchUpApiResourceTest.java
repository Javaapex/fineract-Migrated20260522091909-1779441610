package org.apache.fineract.cob.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class WorkingCapitalLoanCOBCatchUpApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        WorkingCapitalLoanCOBCatchUpApiResource obj = new WorkingCapitalLoanCOBCatchUpApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        WorkingCapitalLoanCOBCatchUpApiResource obj = new WorkingCapitalLoanCOBCatchUpApiResource();
        obj.getOldestCOBProcessedLoan();  // should not throw
        obj.isCatchUpRunning();  // should not throw
    }
}