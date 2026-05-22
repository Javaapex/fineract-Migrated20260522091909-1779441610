package org.apache.fineract.portfolio.loanproduct.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanOverdueDTOTest {

    @Test
    @DisplayName("Test constructor")
    void testConstructor() throws Exception {
        LoanOverdueDTO obj = new LoanOverdueDTO(null, null, null, null);
        assertNotNull(obj);
        obj.isRunInterestRecalculation();
        obj.getLoan();
        obj.getRecalculateFrom();
        obj.getLastChargeAppliedDate();
    }
}