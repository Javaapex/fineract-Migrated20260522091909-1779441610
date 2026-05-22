package org.apache.fineract.portfolio.fund.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FundConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        FundConfiguration obj = new FundConfiguration();
        assertNotNull(obj);
    }
}