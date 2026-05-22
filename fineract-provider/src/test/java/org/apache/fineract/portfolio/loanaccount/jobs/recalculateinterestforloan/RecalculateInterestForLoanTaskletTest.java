package org.apache.fineract.portfolio.loanaccount.jobs.recalculateinterestforloan;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RecalculateInterestForLoanTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RecalculateInterestForLoanTasklet obj = new RecalculateInterestForLoanTasklet();
        assertNotNull(obj);
    }
}