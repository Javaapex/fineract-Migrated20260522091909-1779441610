package org.apache.fineract.portfolio.savings.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        SavingsConfiguration obj = new SavingsConfiguration();
        assertNotNull(obj);
    }
}