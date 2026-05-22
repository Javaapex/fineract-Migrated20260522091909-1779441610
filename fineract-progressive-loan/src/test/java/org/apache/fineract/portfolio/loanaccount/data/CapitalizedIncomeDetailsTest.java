package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CapitalizedIncomeDetailsTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CapitalizedIncomeDetails obj = new CapitalizedIncomeDetails();
        assertNotNull(obj);
    }
}