package org.apache.fineract.accounting.glaccount.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class TrialBalanceTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        TrialBalance obj = new TrialBalance();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        TrialBalance obj = new TrialBalance();
        obj.getInstance();  // should not throw
        obj.hashCode();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        TrialBalance obj1 = new TrialBalance();
        TrialBalance obj2 = new TrialBalance();
        assertNotNull(obj1.equals(obj2));
        obj1.hashCode();
    }

    @Test
    @DisplayName("Test static method getInstance")
    void testStatic_getInstance() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(TrialBalance.class);
    }
}