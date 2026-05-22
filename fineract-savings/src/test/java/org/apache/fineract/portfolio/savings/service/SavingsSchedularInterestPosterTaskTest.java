package org.apache.fineract.portfolio.savings.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class SavingsSchedularInterestPosterTaskTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        SavingsSchedularInterestPosterTask obj = new SavingsSchedularInterestPosterTask();
        assertNotNull(obj);
        obj.setSavingAccounts(null);
        obj.setBackdatedTxnsAllowedTill(true);
    }
}