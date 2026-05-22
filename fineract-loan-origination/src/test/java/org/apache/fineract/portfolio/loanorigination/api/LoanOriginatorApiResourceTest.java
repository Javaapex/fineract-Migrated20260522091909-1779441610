package org.apache.fineract.portfolio.loanorigination.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOriginatorApiResourceTest {

    @Test
    @DisplayName("Test instantiation")
    void testInstantiation() throws Exception {
        LoanOriginatorApiResource obj = new LoanOriginatorApiResource();
        assertNotNull(obj);
    }
}