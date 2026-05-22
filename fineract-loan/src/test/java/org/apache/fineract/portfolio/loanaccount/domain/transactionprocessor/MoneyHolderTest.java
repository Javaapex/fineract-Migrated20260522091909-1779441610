package org.apache.fineract.portfolio.loanaccount.domain.transactionprocessor;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class MoneyHolderTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        MoneyHolder obj = new MoneyHolder();
        assertNotNull(obj);
    }
}