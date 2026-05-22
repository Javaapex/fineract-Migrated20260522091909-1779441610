package org.apache.fineract.portfolio.loanaccount.api.pointintime.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class RetrieveLoansPointInTimeRequestTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        RetrieveLoansPointInTimeRequest obj = new RetrieveLoansPointInTimeRequest();
        assertNotNull(obj);
    }
}