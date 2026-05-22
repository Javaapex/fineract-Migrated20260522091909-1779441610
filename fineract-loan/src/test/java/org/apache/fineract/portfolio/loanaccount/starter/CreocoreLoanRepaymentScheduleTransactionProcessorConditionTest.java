package org.apache.fineract.portfolio.loanaccount.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CreocoreLoanRepaymentScheduleTransactionProcessorConditionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        CreocoreLoanRepaymentScheduleTransactionProcessorCondition obj = new CreocoreLoanRepaymentScheduleTransactionProcessorCondition();
        assertNotNull(obj);
    }
}