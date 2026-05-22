package org.apache.fineract.portfolio.loanproduct.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanDropdownReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanDropdownReadPlatformServiceImpl obj = new LoanDropdownReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}