package org.apache.fineract.portfolio.loanaccount.loanschedule.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTermVariationParamsTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanTermVariationParams obj = new LoanTermVariationParams();
        assertNotNull(obj);
    }
}