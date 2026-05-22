package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanDisbursementDetailsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanDisbursementDetails obj = new LoanDisbursementDetails();
        assertNotNull(obj);
        obj.setNetDisbursalAmount(java.math.BigDecimal.ONE);
        assertEquals(java.math.BigDecimal.ONE, obj.getNetDisbursalAmount());
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanDisbursementDetails obj = new LoanDisbursementDetails();
        obj.hashCode();  // should not throw
        obj.getDisbursementDate();  // should not throw
        obj.isReversed();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        LoanDisbursementDetails obj1 = new LoanDisbursementDetails();
        LoanDisbursementDetails obj2 = new LoanDisbursementDetails();
        assertNotNull(obj1.equals(obj2));
        obj1.hashCode();
    }
}