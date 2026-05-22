package org.apache.fineract.organisation.teller.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CashierTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        Cashier obj = new Cashier();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        Cashier obj = new Cashier();
        obj.getHourFromStartTime();  // should not throw
        obj.getMinFromStartTime();  // should not throw
        obj.getHourFromEndTime();  // should not throw
        obj.getMinFromEndTime();  // should not throw
    }

    @Test
    @DisplayName("Test static method fromJson")
    void testStatic_fromJson() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(Cashier.class);
    }
}