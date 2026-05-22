package org.apache.fineract.portfolio.loanaccount.jobs.transferfeechargeforloans;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TransferFeeChargeForLoansConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        TransferFeeChargeForLoansConfig obj = new TransferFeeChargeForLoansConfig();
        assertNotNull(obj);
    }
}