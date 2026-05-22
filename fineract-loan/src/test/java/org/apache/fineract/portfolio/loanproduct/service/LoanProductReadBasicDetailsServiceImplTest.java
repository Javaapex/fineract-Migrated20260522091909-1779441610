package org.apache.fineract.portfolio.loanproduct.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductReadBasicDetailsServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanProductReadBasicDetailsServiceImpl obj = new LoanProductReadBasicDetailsServiceImpl();
        assertNotNull(obj);
    }
}