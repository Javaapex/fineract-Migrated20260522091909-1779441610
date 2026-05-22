package org.apache.fineract.portfolio.delinquency.api.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyMinimumPaymentPeriodAndRuleResponseTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DelinquencyMinimumPaymentPeriodAndRuleResponse obj = new DelinquencyMinimumPaymentPeriodAndRuleResponse();
        assertNotNull(obj);
    }
}