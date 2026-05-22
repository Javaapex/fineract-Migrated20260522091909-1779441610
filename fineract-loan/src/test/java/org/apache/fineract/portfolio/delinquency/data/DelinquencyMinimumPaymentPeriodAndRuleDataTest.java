package org.apache.fineract.portfolio.delinquency.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyMinimumPaymentPeriodAndRuleDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DelinquencyMinimumPaymentPeriodAndRuleData obj = new DelinquencyMinimumPaymentPeriodAndRuleData();
        assertNotNull(obj);
    }
}