package org.apache.fineract.portfolio.loanaccount.repository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CustomizedLoanCapitalizedIncomeBalanceRepositoryImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CustomizedLoanCapitalizedIncomeBalanceRepositoryImpl obj = new CustomizedLoanCapitalizedIncomeBalanceRepositoryImpl();
        assertNotNull(obj);
    }
}