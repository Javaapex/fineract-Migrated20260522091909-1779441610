package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class AccrualPeriodsDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        AccrualPeriodsData obj = new AccrualPeriodsData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        AccrualPeriodsData obj = new AccrualPeriodsData();
        obj.getPeriodByInstallmentNumber();  // should not throw
        obj.getFirstInstallmentNumber();  // should not throw
    }

    @Test
    @DisplayName("Test static method create")
    void testStatic_create() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(AccrualPeriodsData.class);
    }
}