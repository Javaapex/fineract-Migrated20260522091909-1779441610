package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountTransactionSummaryWrapperTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SavingsAccountTransactionSummaryWrapper obj = new SavingsAccountTransactionSummaryWrapper();
        assertNotNull(obj);
    }
}