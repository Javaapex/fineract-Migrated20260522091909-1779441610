package org.apache.fineract.portfolio.loanaccount.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AdvancedPaymentScheduleTransactionProcessorConditionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        AdvancedPaymentScheduleTransactionProcessorCondition obj = new AdvancedPaymentScheduleTransactionProcessorCondition();
        assertNotNull(obj);
    }
}