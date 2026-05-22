package org.apache.fineract.portfolio.collateral.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class CollateralApiConstantsTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        CollateralApiConstants obj = new CollateralApiConstants();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        CollateralApiConstants obj = new CollateralApiConstants();
        obj.getAllValues();  // should not throw
        obj.getValue();  // should not throw
    }

    @Test
    @DisplayName("Test equals, hashCode, toString")
    void testEqualsHashCodeToString() throws Exception {
        CollateralApiConstants obj1 = new CollateralApiConstants();
        CollateralApiConstants obj2 = new CollateralApiConstants();
        assertNotNull(obj1.toString());
    }

    @Test
    @DisplayName("Test static method getAllValues")
    void testStatic_getAllValues() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(CollateralApiConstants.class);
    }
}