package org.apache.fineract.portfolio.loanaccount.api.pointintime;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoansPointInTimeApiDelegateTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoansPointInTimeApiDelegate obj = new LoansPointInTimeApiDelegate();
        assertNotNull(obj);
    }
}