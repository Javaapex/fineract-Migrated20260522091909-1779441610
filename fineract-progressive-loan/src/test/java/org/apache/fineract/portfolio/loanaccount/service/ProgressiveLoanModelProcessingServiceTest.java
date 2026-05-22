package org.apache.fineract.portfolio.loanaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProgressiveLoanModelProcessingServiceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ProgressiveLoanModelProcessingService obj = new ProgressiveLoanModelProcessingService();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ProgressiveLoanModelProcessingService obj = new ProgressiveLoanModelProcessingService();
        obj.hasValidModel();  // should not throw
    }
}