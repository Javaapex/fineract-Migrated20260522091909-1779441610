package org.apache.fineract.portfolio.loanaccount.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RecalculateInterestPosterTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RecalculateInterestPoster obj = new RecalculateInterestPoster();
        assertNotNull(obj);
    }
}