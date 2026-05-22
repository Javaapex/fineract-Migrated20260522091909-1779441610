package org.apache.fineract.portfolio.account.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanAccountTransfersServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanAccountTransfersServiceImpl obj = new LoanAccountTransfersServiceImpl();
        assertNotNull(obj);
    }
}