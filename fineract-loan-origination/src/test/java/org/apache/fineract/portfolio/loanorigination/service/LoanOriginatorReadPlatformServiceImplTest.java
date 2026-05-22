package org.apache.fineract.portfolio.loanorigination.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOriginatorReadPlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanOriginatorReadPlatformServiceImpl obj = new LoanOriginatorReadPlatformServiceImpl();
        assertNotNull(obj);
    }
}