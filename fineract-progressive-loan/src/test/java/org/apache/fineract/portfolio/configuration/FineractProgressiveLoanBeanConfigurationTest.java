package org.apache.fineract.portfolio.configuration;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FineractProgressiveLoanBeanConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FineractProgressiveLoanBeanConfiguration obj = new FineractProgressiveLoanBeanConfiguration();
        assertNotNull(obj);
    }
}