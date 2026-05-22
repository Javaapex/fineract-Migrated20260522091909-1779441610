package org.apache.fineract.portfolio.loanaccount.guarantor.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class GuarantorFundingTransactionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        GuarantorFundingTransaction obj = new GuarantorFundingTransaction();
        assertNotNull(obj);
    }
}