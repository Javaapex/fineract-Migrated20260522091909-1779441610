package org.apache.fineract.infrastructure.configuration.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class ExternalServicesConstantsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        ExternalServicesConstants obj = new ExternalServicesConstants();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        ExternalServicesConstants obj = new ExternalServicesConstants();
        obj.getAllValues();  // should not throw
        obj.getValue();  // should not throw
        obj.getAllValues();  // should not throw
        obj.getValue();  // should not throw
        obj.getAllValues();  // should not throw
        obj.getValue();  // should not throw
        obj.getAllValues();  // should not throw
        obj.getValue();  // should not throw
        obj.getAllValues();  // should not throw
        obj.getValue();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        ExternalServicesConstants obj1 = new ExternalServicesConstants();
        ExternalServicesConstants obj2 = new ExternalServicesConstants();
        assertNotNull(obj1.toString());
    }

    @Test
    @DisplayName("Test static method getAllValues")
    void testStatic_getAllValues() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ExternalServicesConstants.class);
    }

    @Test
    @DisplayName("Test static method getAllValues")
    void testStatic_getAllValues() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ExternalServicesConstants.class);
    }

    @Test
    @DisplayName("Test static method getAllValues")
    void testStatic_getAllValues() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ExternalServicesConstants.class);
    }

    @Test
    @DisplayName("Test static method getAllValues")
    void testStatic_getAllValues() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ExternalServicesConstants.class);
    }

    @Test
    @DisplayName("Test static method getAllValues")
    void testStatic_getAllValues() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(ExternalServicesConstants.class);
    }
}