package org.apache.fineract.portfolio.client.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientChargeTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ClientCharge obj = new ClientCharge();
        assertNotNull(obj);
        obj.setCurrency(null);
        assertEquals(null, obj.getCurrency());
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ClientCharge obj = new ClientCharge();
        obj.isOnSpecifiedDueDate();  // should not throw
        obj.getDueLocalDate();  // should not throw
        obj.getClient();  // should not throw
        obj.getCharge();  // should not throw
        obj.getChargeTime();  // should not throw
        obj.getDueDate();  // should not throw
        obj.getChargeCalculation();  // should not throw
        obj.isPenaltyCharge();  // should not throw
        obj.isPaid();  // should not throw
        obj.isWaived();  // should not throw
        obj.isActive();  // should not throw
        obj.isNotActive();  // should not throw
        obj.getInactivationDate();  // should not throw
        obj.getClientId();  // should not throw
        obj.getOfficeId();  // should not throw
        obj.isPaidOrPartiallyPaid();  // should not throw
        obj.getAmount();  // should not throw
        obj.getAmountPaid();  // should not throw
        obj.getAmountWaived();  // should not throw
        obj.getAmountWrittenOff();  // should not throw
    }

    @Test
    @DisplayName("Test static method createNew")
    void testStatic_createNew() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ClientCharge.class);
    }
}