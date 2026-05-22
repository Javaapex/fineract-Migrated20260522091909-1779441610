package org.apache.fineract.portfolio.loanaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ReplayedTransactionBusinessEventServiceImplTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        ReplayedTransactionBusinessEventServiceImpl obj = new ReplayedTransactionBusinessEventServiceImpl();
        assertNotNull(obj);
    }
}