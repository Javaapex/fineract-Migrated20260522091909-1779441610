package org.apache.fineract.portfolio.loanorigination.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOriginatorLinkingServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanOriginatorLinkingServiceImpl obj = new LoanOriginatorLinkingServiceImpl();
        assertNotNull(obj);
    }
}