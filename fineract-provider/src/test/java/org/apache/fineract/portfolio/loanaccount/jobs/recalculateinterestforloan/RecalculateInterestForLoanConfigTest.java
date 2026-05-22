package org.apache.fineract.portfolio.loanaccount.jobs.recalculateinterestforloan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RecalculateInterestForLoanConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RecalculateInterestForLoanConfig obj = new RecalculateInterestForLoanConfig();
        assertNotNull(obj);
    }
}