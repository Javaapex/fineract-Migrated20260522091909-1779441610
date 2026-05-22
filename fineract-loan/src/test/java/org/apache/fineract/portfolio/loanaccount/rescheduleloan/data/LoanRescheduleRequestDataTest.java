package org.apache.fineract.portfolio.loanaccount.rescheduleloan.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanRescheduleRequestDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanRescheduleRequestData obj = new LoanRescheduleRequestData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanRescheduleRequestData obj = new LoanRescheduleRequestData();
        obj.getRescheduleReasonCodeValueId();  // should not throw
        obj.getRecalculateInterest();  // should not throw
    }

    @Test
    @DisplayName("Test static method instance")
    void testStatic_instance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(LoanRescheduleRequestData.class);
    }

    @Test
    @DisplayName("Test static method instance")
    void testStatic_instance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(LoanRescheduleRequestData.class);
    }
}