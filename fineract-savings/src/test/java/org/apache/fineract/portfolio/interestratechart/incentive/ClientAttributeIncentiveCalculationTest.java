package org.apache.fineract.portfolio.interestratechart.incentive;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientAttributeIncentiveCalculationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ClientAttributeIncentiveCalculation obj = new ClientAttributeIncentiveCalculation();
        assertNotNull(obj);
    }
}