package org.apache.fineract.investor.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class InvestorModuleIsEnabledConditionTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        InvestorModuleIsEnabledCondition obj = new InvestorModuleIsEnabledCondition();
        assertNotNull(obj);
    }
}