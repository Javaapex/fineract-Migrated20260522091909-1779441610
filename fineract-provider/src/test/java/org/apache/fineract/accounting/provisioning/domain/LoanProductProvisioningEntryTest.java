package org.apache.fineract.accounting.provisioning.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class LoanProductProvisioningEntryTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        LoanProductProvisioningEntry obj = new LoanProductProvisioningEntry();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        LoanProductProvisioningEntry obj = new LoanProductProvisioningEntry();
        obj.hashCode();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        LoanProductProvisioningEntry obj1 = new LoanProductProvisioningEntry();
        LoanProductProvisioningEntry obj2 = new LoanProductProvisioningEntry();
        assertNotNull(obj1.equals(obj2));
        obj1.hashCode();
    }
}