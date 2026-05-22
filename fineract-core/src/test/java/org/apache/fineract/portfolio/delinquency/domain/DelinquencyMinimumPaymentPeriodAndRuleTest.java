package org.apache.fineract.portfolio.delinquency.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyMinimumPaymentPeriodAndRuleTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DelinquencyMinimumPaymentPeriodAndRule obj = new DelinquencyMinimumPaymentPeriodAndRule();
        assertNotNull(obj);
    }
}