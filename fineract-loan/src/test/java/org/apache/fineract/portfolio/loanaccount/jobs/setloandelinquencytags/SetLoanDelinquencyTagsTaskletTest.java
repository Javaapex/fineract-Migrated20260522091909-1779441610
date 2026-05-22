package org.apache.fineract.portfolio.loanaccount.jobs.setloandelinquencytags;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SetLoanDelinquencyTagsTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SetLoanDelinquencyTagsTasklet obj = new SetLoanDelinquencyTagsTasklet();
        assertNotNull(obj);
    }
}