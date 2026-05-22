package org.apache.fineract.portfolio.floatingrates.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FloatingRatesConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FloatingRatesConfiguration obj = new FloatingRatesConfiguration();
        assertNotNull(obj);
    }
}