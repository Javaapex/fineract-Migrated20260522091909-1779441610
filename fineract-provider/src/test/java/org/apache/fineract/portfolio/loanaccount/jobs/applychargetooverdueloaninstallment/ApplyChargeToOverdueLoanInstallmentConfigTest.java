package org.apache.fineract.portfolio.loanaccount.jobs.applychargetooverdueloaninstallment;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ApplyChargeToOverdueLoanInstallmentConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ApplyChargeToOverdueLoanInstallmentConfig obj = new ApplyChargeToOverdueLoanInstallmentConfig();
        assertNotNull(obj);
    }
}