package org.apache.fineract.portfolio.delinquency.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DelinquencyConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        DelinquencyConfiguration obj = new DelinquencyConfiguration();
        assertNotNull(obj);
    }
}