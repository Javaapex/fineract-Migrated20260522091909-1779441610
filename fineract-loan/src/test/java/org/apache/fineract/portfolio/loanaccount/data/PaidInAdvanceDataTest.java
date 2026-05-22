package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class PaidInAdvanceDataTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        PaidInAdvanceData obj = new PaidInAdvanceData();
        assertNotNull(obj);
    }
}