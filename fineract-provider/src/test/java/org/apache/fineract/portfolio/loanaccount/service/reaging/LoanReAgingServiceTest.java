package org.apache.fineract.portfolio.loanaccount.service.reaging;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanReAgingServiceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanReAgingService obj = new LoanReAgingService();
        assertNotNull(obj);
    }
}