package org.apache.fineract.portfolio.savings.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountTransactionDataComparatorTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SavingsAccountTransactionDataComparator obj = new SavingsAccountTransactionDataComparator();
        assertNotNull(obj);
    }
}