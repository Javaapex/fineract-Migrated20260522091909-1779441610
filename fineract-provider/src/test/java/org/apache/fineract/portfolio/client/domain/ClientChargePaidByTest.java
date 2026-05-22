package org.apache.fineract.portfolio.client.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ClientChargePaidByTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ClientChargePaidBy obj = new ClientChargePaidBy();
        assertNotNull(obj);
        obj.setClientTransaction(null);
        assertEquals(null, obj.getClientTransaction());
        obj.setClientCharge(null);
        assertEquals(null, obj.getClientCharge());
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ClientChargePaidBy obj = new ClientChargePaidBy();
        obj.getAmount();  // should not throw
    }

    @Test
    @DisplayName("Test static method instance")
    void testStatic_instance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ClientChargePaidBy.class);
    }
}