package org.apache.fineract.portfolio.loanaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanTermVariationsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanTermVariations obj = new LoanTermVariations();
        assertNotNull(obj);
        obj.setDateValue(null);
        assertEquals(null, obj.getDateValue());
        obj.setTermApplicableFrom(null);
        assertEquals(null, obj.getTermApplicableFrom());
        obj.setDecimalValue(java.math.BigDecimal.ONE);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanTermVariations obj = new LoanTermVariations();
        obj.getTermType();  // should not throw
        obj.getTermValue();  // should not throw
        obj.getOnLoanStatus();  // should not throw
        obj.isActive();  // should not throw
    }
}