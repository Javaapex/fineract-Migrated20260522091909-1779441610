package org.apache.fineract.portfolio.loanorigination.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOriginatorsApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanOriginatorsApiResource obj = new LoanOriginatorsApiResource();
        assertNotNull(obj);
    }
}