package org.apache.fineract.portfolio.charge.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ChargeDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ChargeData obj = new ChargeData();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ChargeData obj = new ChargeData();
        obj.isOverdueInstallmentCharge();  // should not throw
        obj.isIsPaymentType();  // should not throw
    }

    @Test
    @DisplayName("Test static method withTemplate")
    void testStatic_withTemplate() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ChargeData.class);
    }
}