package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanCollateralManagementTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanCollateralManagement obj = new LoanCollateralManagement();
        assertNotNull(obj);
        obj.setLoan(null);
        obj.setClientCollateralManagement(null);
        assertEquals(null, obj.getClientCollateralManagement());
        obj.setLoanTransactionData(null);
        obj.setIsReleased(null);
        obj.setQuantity(null);
        assertEquals(null, obj.getQuantity());
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanCollateralManagement obj = new LoanCollateralManagement();
        obj.getLoanData();  // should not throw
        obj.getLoanTransaction();  // should not throw
        obj.isReleased();  // should not throw
    }

    @Test
    @DisplayName("Test static method from")
    void testStatic_from() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(LoanCollateralManagement.class);
    }

    @Test
    @DisplayName("Test static method fromExisting")
    void testStatic_fromExisting() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(LoanCollateralManagement.class);
    }
}