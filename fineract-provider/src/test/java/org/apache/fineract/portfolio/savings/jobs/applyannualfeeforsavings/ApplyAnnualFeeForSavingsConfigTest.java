package org.apache.fineract.portfolio.savings.jobs.applyannualfeeforsavings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ApplyAnnualFeeForSavingsConfigTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ApplyAnnualFeeForSavingsConfig obj = new ApplyAnnualFeeForSavingsConfig();
        assertNotNull(obj);
    }
}