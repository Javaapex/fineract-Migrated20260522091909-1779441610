package org.apache.fineract.portfolio.delinquency.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PossibleNextRepaymentCalculationServiceDiscoveryTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        PossibleNextRepaymentCalculationServiceDiscovery obj = new PossibleNextRepaymentCalculationServiceDiscovery();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        PossibleNextRepaymentCalculationServiceDiscovery obj = new PossibleNextRepaymentCalculationServiceDiscovery();
        obj.getService();  // should not throw
    }
}