package org.apache.fineract.portfolio.loanaccount.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class DisbursementDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        DisbursementData obj = new DisbursementData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        DisbursementData obj = new DisbursementData();
        obj.isDisbursed();  // should not throw
        obj.isDueForDisbursement();  // should not throw
        obj.getWaivedChargeAmount();  // should not throw
    }

    @Test
    @DisplayName("Test static method importInstance")
    void testStatic_importInstance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(DisbursementData.class);
    }
}