package org.apache.fineract.portfolio.rate.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RateConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RateConfiguration obj = new RateConfiguration();
        assertNotNull(obj);
    }
}