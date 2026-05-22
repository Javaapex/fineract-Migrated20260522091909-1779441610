package org.apache.fineract.portfolio.loanaccount.api.pointintime;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoansPointInTimeApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoansPointInTimeApiResource obj = new LoansPointInTimeApiResource();
        assertNotNull(obj);
    }
}