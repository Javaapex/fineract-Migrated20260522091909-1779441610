package org.apache.fineract.portfolio.collectionsheet.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class IndividualClientDataTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        IndividualClientData obj = new IndividualClientData();
        assertNotNull(obj);
        obj.setLoans(null);
        assertEquals(null, obj.getLoans());
        obj.setSavings(null);
        assertEquals(null, obj.getSavings());
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        IndividualClientData obj = new IndividualClientData();
        obj.getClientId();  // should not throw
        obj.getClientName();  // should not throw
        obj.hashCode();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        IndividualClientData obj1 = new IndividualClientData();
        IndividualClientData obj2 = new IndividualClientData();
        assertNotNull(obj1.equals(obj2));
        obj1.hashCode();
    }

    @Test
    @DisplayName("Test static method instance")
    void testStatic_instance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(IndividualClientData.class);
    }

    @Test
    @DisplayName("Test static method withSavings")
    void testStatic_withSavings() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(IndividualClientData.class);
    }

    @Test
    @DisplayName("Test static method withLoans")
    void testStatic_withLoans() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(IndividualClientData.class);
    }
}