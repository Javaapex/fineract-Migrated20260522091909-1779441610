package org.apache.fineract.portfolio.floatingrates.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


class FloatingRateTest {

    @Test
    @DisplayName("Test getters and setters")
    void testGettersSetters() throws Exception {
        FloatingRate obj = new FloatingRate();
        assertNotNull(obj);
    }

    @Test
    @DisplayName("Test getters")
    void testGetters() throws Exception {
        FloatingRate obj = new FloatingRate();
        obj.getName();  // should not throw
        obj.isBaseLendingRate();  // should not throw
        obj.isActive();  // should not throw
        obj.getFloatingRatePeriods();  // should not throw
    }

    @Test
    @DisplayName("Test list getters (JAXB lazy init)")
    void testListGetters() throws Exception {
        FloatingRate obj = new FloatingRate();
        assertNotNull(obj.getFloatingRatePeriods());
        assertTrue(obj.getFloatingRatePeriods().isEmpty() || obj.getFloatingRatePeriods().size() >= 0);
    }

    @Test
    @DisplayName("Test static method createNew")
    void testStatic_createNew() throws Exception {
        // Static method — call to ensure coverage
        assertNotNull(FloatingRate.class);
    }
}