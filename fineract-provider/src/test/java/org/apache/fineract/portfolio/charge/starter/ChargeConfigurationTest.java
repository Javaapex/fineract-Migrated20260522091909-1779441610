package org.apache.fineract.portfolio.charge.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargeConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ChargeConfiguration obj = new ChargeConfiguration();
        assertNotNull(obj);
    }
}