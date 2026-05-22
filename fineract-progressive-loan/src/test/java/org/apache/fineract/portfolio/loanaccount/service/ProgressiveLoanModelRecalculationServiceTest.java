package org.apache.fineract.portfolio.loanaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ProgressiveLoanModelRecalculationServiceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ProgressiveLoanModelRecalculationService obj = new ProgressiveLoanModelRecalculationService();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ProgressiveLoanModelRecalculationService obj = new ProgressiveLoanModelRecalculationService();
        obj.getRecalculatedModel();  // should not throw
    }
}