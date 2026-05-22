package org.apache.fineract.portfolio.loanaccount.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProgressiveLoanAccountConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ProgressiveLoanAccountConfiguration obj = new ProgressiveLoanAccountConfiguration();
        assertNotNull(obj);
    }
}