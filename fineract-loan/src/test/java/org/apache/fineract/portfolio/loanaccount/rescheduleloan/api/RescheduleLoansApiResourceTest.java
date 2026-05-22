package org.apache.fineract.portfolio.loanaccount.rescheduleloan.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RescheduleLoansApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RescheduleLoansApiResource obj = new RescheduleLoansApiResource();
        assertNotNull(obj);
    }
}