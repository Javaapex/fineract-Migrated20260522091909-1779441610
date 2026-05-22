package org.apache.fineract.portfolio.loanaccount.jobs.updateloanarrearsageing;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class UpdateLoanArrearsAgeingConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        UpdateLoanArrearsAgeingConfig obj = new UpdateLoanArrearsAgeingConfig();
        assertNotNull(obj);
    }
}