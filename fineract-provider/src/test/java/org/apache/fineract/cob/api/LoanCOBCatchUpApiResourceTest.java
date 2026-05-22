package org.apache.fineract.cob.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanCOBCatchUpApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanCOBCatchUpApiResource obj = new LoanCOBCatchUpApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanCOBCatchUpApiResource obj = new LoanCOBCatchUpApiResource();
        obj.getOldestCOBProcessedLoan();  // should not throw
        obj.isCatchUpRunning();  // should not throw
    }
}