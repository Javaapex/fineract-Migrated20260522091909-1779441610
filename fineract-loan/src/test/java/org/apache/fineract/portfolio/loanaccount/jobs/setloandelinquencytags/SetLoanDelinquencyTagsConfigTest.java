package org.apache.fineract.portfolio.loanaccount.jobs.setloandelinquencytags;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SetLoanDelinquencyTagsConfigTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SetLoanDelinquencyTagsConfig obj = new SetLoanDelinquencyTagsConfig();
        assertNotNull(obj);
        obj.setLoanDelinquencyTagsStep("test");
        obj.setLoanDelinquencyTagsJob("test");
        obj.setLoanDelinquencyTagsTasklet("test");
    }
}