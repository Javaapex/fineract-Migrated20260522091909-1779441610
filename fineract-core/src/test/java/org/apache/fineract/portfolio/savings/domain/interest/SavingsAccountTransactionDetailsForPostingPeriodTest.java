package org.apache.fineract.portfolio.savings.domain.interest;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountTransactionDetailsForPostingPeriodTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SavingsAccountTransactionDetailsForPostingPeriod obj = new SavingsAccountTransactionDetailsForPostingPeriod();
        assertNotNull(obj);
    }
}