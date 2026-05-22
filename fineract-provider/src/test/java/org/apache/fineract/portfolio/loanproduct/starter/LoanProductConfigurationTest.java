package org.apache.fineract.portfolio.loanproduct.starter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductConfigurationTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanProductConfiguration obj = new LoanProductConfiguration();
        assertNotNull(obj);
    }
}