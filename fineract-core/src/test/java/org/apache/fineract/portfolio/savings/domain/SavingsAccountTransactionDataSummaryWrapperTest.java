package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountTransactionDataSummaryWrapperTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SavingsAccountTransactionDataSummaryWrapper obj = new SavingsAccountTransactionDataSummaryWrapper();
        assertNotNull(obj);
    }
}