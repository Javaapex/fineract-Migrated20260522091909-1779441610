package org.apache.fineract.portfolio.loanorigination.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOriginationModuleIsEnabledConditionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanOriginationModuleIsEnabledCondition obj = new LoanOriginationModuleIsEnabledCondition();
        assertNotNull(obj);
    }
}