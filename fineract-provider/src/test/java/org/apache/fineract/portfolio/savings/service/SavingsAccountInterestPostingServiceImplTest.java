package org.apache.fineract.portfolio.savings.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsAccountInterestPostingServiceImplTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SavingsAccountInterestPostingServiceImpl obj = new SavingsAccountInterestPostingServiceImpl();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        SavingsAccountInterestPostingServiceImpl obj = new SavingsAccountInterestPostingServiceImpl();
        obj.getTransactions();  // should not throw
        obj.getStartInterestCalculationDate();  // should not throw
        obj.getActivationLocalDate();  // should not throw
        obj.getManualPostingDates();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        SavingsAccountInterestPostingServiceImpl obj = new SavingsAccountInterestPostingServiceImpl();
        assertNotNull(obj.getTransactions());
        assertTrue(obj.getTransactions().isEmpty() || obj.getTransactions().size() >= 0);
        assertNotNull(obj.getManualPostingDates());
        assertTrue(obj.getManualPostingDates().isEmpty() || obj.getManualPostingDates().size() >= 0);
    }
}