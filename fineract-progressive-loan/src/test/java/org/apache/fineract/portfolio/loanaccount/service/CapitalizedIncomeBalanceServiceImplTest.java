package org.apache.fineract.portfolio.loanaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CapitalizedIncomeBalanceServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CapitalizedIncomeBalanceServiceImpl obj = new CapitalizedIncomeBalanceServiceImpl();
        assertNotNull(obj);
    }
}