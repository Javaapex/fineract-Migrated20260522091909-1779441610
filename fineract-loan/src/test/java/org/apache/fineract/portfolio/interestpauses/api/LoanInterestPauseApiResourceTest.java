package org.apache.fineract.portfolio.interestpauses.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanInterestPauseApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanInterestPauseApiResource obj = new LoanInterestPauseApiResource();
        assertNotNull(obj);
    }
}