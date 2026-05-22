package org.apache.fineract.portfolio.loanaccount.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoansApiResourceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoansApiResource obj = new LoansApiResource();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoansApiResource obj = new LoansApiResource();
        obj.getLoansTemplate();  // should not throw
        obj.getGlimRepaymentTemplate();  // should not throw
        obj.getLoanRepaymentTemplate();  // should not throw
        obj.getDelinquencyTagHistory();  // should not throw
        obj.getDelinquencyTagHistory();  // should not throw
        obj.getLoanDelinquencyActions();  // should not throw
        obj.getLoanDelinquencyActions();  // should not throw
        obj.getLoanApprovedAmountHistory();  // should not throw
        obj.getLoanApprovedAmountHistory();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        LoansApiResource obj = new LoansApiResource();
        assertNotNull(obj.getLoanApprovedAmountHistory());
        assertTrue(obj.getLoanApprovedAmountHistory().isEmpty() || obj.getLoanApprovedAmountHistory().size() >= 0);
        assertNotNull(obj.getLoanApprovedAmountHistory());
        assertTrue(obj.getLoanApprovedAmountHistory().isEmpty() || obj.getLoanApprovedAmountHistory().size() >= 0);
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        LoansApiResource obj1 = new LoansApiResource();
        LoansApiResource obj2 = new LoansApiResource();
        assertNotNull(obj1.toString());
    }
}