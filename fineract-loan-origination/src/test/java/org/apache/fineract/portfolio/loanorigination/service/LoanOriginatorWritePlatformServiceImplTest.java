package org.apache.fineract.portfolio.loanorigination.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOriginatorWritePlatformServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanOriginatorWritePlatformServiceImpl obj = new LoanOriginatorWritePlatformServiceImpl();
        assertNotNull(obj);
    }
}