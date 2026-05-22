package org.apache.fineract.portfolio.loanaccount.jobs.updateloanarrearsageing;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateLoanArrearsAgeingTaskletTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateLoanArrearsAgeingTasklet obj = new UpdateLoanArrearsAgeingTasklet();
        assertNotNull(obj);
    }
}